package com.user.DSAForgebot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import com.user.DSAForgebot.db.*;

import java.util.TreeMap;
import java.util.LinkedList;

public class DSAForgebot extends TelegramLongPollingBot {

    private static final LinkedList<String> DIFFICULTIES = new LinkedList<>();
    private static final LinkedList<String> DATA_STRUCTURES = new LinkedList<>();
    static {
        DIFFICULTIES.add("Easy");
        DIFFICULTIES.add("Medium");
        DIFFICULTIES.add("Hard");

        DATA_STRUCTURES.add("Array");
        DATA_STRUCTURES.add("LinkedList");
        DATA_STRUCTURES.add("Stack");
        DATA_STRUCTURES.add("Queue");
        DATA_STRUCTURES.add("Tree");
        DATA_STRUCTURES.add("Graph");
    }


    private final TreeMap<String, TreeMap<String, LinkedList<String>>> repository = new TreeMap<>();
    private final TreeMap<Long, UserSession> userSessions = new TreeMap<>();

    // Session states.
    private enum SessionState {
        WAITING_FOR_MENU,
        WAITING_FOR_DS,
        WAITING_FOR_DIFF,
        IN_PROGRESS     // Interactive session in progress.
    }

    public DSAForgebot() {
        initializeRepository();
    }

    // Initializes the fallback repository (if needed).
    private void initializeRepository() {
        for (String diff : DIFFICULTIES) {
            TreeMap<String, LinkedList<String>> dsMap = new TreeMap<>();
            for (String ds : DATA_STRUCTURES) {
                dsMap.put(ds, new LinkedList<>());
            }
            repository.put(diff, dsMap);
        }
        // Example: fallback for Easy Array.
        repository.get("Easy").get("Array").addAll(new LinkedList<String>() {{
            add("https://leetcode.com/problems/two-sum");
            add("https://leetcode.com/problems/best-time-to-buy-and-sell-stock");
        }});
    }

    @Override
    public void onUpdateReceived(Update update) {
        long chatId = 0;
        String text = "";

        // Extract text from message or callback.
        if (update.hasMessage() && update.getMessage().hasText()) {
            chatId = update.getMessage().getChatId();
            text = update.getMessage().getText().trim();
        } else if (update.hasCallbackQuery()) {
            chatId = update.getCallbackQuery().getMessage().getChatId();
            text = update.getCallbackQuery().getData();
        } else {
            return;
        }


        if (text.startsWith("/register")) {
            String[] parts = text.split("\\s+");
            if (parts.length == 3) {
                boolean success = new UserDAO().registerUser(parts[1], parts[2]);
                sendMessage(chatId, success ? "Registration successful!" : "Registration failed. Username may already exist.");
            } else {
                sendMessage(chatId, "Usage: /register username password");
            }
            return;
        }
        if (text.startsWith("/login")) {
            String[] parts = text.split("\\s+");
            if (parts.length == 3) {
                boolean success = new UserDAO().loginUser(parts[1], parts[2]);
                if (success) {
                    userSessions.putIfAbsent(chatId, new UserSession());
                    userSessions.get(chatId).username = parts[1];
                    sendMessage(chatId, "Login successful! Type /proceed to continue.");
                } else {
                    sendMessage(chatId, "Login failed. Check your credentials.");
                }
            } else {
                sendMessage(chatId, "Usage: /login username password");
            }
            return;
        }


        if (text.equalsIgnoreCase("/proceed")) {
            userSessions.putIfAbsent(chatId, new UserSession());
            UserSession session = userSessions.get(chatId);
            if (session.username == null) {
                sendMessage(chatId, "Please login using /login username password before proceeding.");
                return;
            }
            session.resetInteractive();
            sendMessage(chatId, "Welcome to DSAForgebot! Please select a data structure:", getDataStructureKeyboard());
            session.state = SessionState.WAITING_FOR_DS;
            return;
        }

        if (text.equalsIgnoreCase("/stop")) {
            userSessions.remove(chatId);
            sendMessage(chatId, "Session terminated. Type /proceed to begin again.");
            return;
        }

        if (text.equalsIgnoreCase("/summery")) {
            UserSession session = userSessions.get(chatId);
            if (session == null || session.username == null) {
                sendMessage(chatId, "You need to login using /login command.");
            } else {
                TreeMap<String, TreeMap<String, Integer>> summaryMap = new UserStatsDAO().getSummaryMap(session.username);
                StringBuilder sb = new StringBuilder("Your Summary:\n");
                if (summaryMap.isEmpty()) {
                    sb.append("No problems solved yet.");
                } else {
                    summaryMap.forEach((ds, diffMap) -> {
                        sb.append(ds).append(":\n");
                        diffMap.forEach((diff, count) -> sb.append("  ").append(diff).append(": ").append(count).append("\n"));
                    });
                }
                sendMessage(chatId, sb.toString());
            }
            return;
        }

        if (text.equalsIgnoreCase("/reset")) {
            UserSession session = userSessions.get(chatId);
            if (session == null || session.username == null) {
                sendMessage(chatId, "You need to login using /login command.");
            } else {
                new UserStatsDAO().resetStats(session.username);
                sendMessage(chatId, "Your statistics have been reset.");
            }
            return;
        }

        // Ensure session exists.
        userSessions.putIfAbsent(chatId, new UserSession());
        UserSession session = userSessions.get(chatId);

        switch (session.state) {
            case WAITING_FOR_DS:
                if (DATA_STRUCTURES.contains(text)) {
                    session.dataStructure = text;
                    session.state = SessionState.WAITING_FOR_DIFF;
                    sendMessage(chatId, "Data Structure selected: " + text + "\nNow, choose a difficulty:", getDifficultyKeyboard());
                } else {
                    sendMessage(chatId, "Invalid selection. Please choose from the options:", getDataStructureKeyboard());
                }
                break;
            case WAITING_FOR_DIFF:
                if (DIFFICULTIES.contains(text)) {
                    session.difficulty = text;
                    session.problemIndex = 0;
                    session.state = SessionState.IN_PROGRESS;
                    sendNextProblem(chatId, session);
                } else {
                    sendMessage(chatId, "Invalid selection. Please choose a difficulty:", getDifficultyKeyboard());
                }
                break;
            case IN_PROGRESS:
                if (text.equals("next")) {
                    sendNextProblem(chatId, session);
                } else if (text.equals("increase")) {
                    int idx = DIFFICULTIES.indexOf(session.difficulty);
                    if (idx < DIFFICULTIES.size() - 1) {
                        session.difficulty = DIFFICULTIES.get(idx + 1);
                        session.problemIndex = 0;
                        sendMessage(chatId, "Difficulty increased to " + session.difficulty + ".");
                        sendNextProblem(chatId, session);
                    } else {
                        sendMessage(chatId, "You are already at the highest difficulty.");
                    }
                } else if (text.equals("change")) {
                    session.resetInteractive();
                    sendMessage(chatId, "Changing settings. Please select a data structure:", getDataStructureKeyboard());
                    session.state = SessionState.WAITING_FOR_DS;
                } else {
                    sendMessage(chatId, "Please click 'Next Problem' to continue, 'Increase Difficulty' to move up, or 'Change' to modify settings.", getPostCompletionKeyboard(session));
                }
                break;
            default:
                sendMessage(chatId, "Unknown command. Type /proceed to begin.");
                break;
        }
    }

    // Retrieves the next problem from the database.
    private void sendNextProblem(long chatId, UserSession session) {
        LinkedList<String> questions = new LinkedList<>(new QuestionsDAO().getQuestions(session.difficulty, session.dataStructure));
        if (session.problemIndex < questions.size()) {
            String problemUrl = questions.get(session.problemIndex++);
            sendMessage(chatId, "[" + session.difficulty + "] " + session.dataStructure + " Problem: " + problemUrl, getNextProblemKeyboard());
            if (session.username != null) {
                new UserStatsDAO().incrementSolved(session.username, session.dataStructure, session.difficulty);
            }
        } else {
            sendMessage(chatId, "You've completed all " + session.difficulty + " problems for " + session.dataStructure + ". Choose an option:", getPostCompletionKeyboard(session));
        }
    }

    // Keyboard for Data Structure selection.
    private InlineKeyboardMarkup getDataStructureKeyboard() {
        LinkedList<LinkedList<InlineKeyboardButton>> keyboard = new LinkedList<>();
        for (String ds : DATA_STRUCTURES) {
            InlineKeyboardButton btn = InlineKeyboardButton.builder().text(ds).callbackData(ds).build();
            LinkedList<InlineKeyboardButton> row = new LinkedList<>(); row.add(btn);
            keyboard.add(row);
        }
        return InlineKeyboardMarkup.builder().keyboard(keyboard).build();
    }

    // Keyboard for Difficulty selection.
    private InlineKeyboardMarkup getDifficultyKeyboard() {
        LinkedList<LinkedList<InlineKeyboardButton>> keyboard = new LinkedList<>();
        for (String diff : DIFFICULTIES) {
            InlineKeyboardButton btn = InlineKeyboardButton.builder().text(diff).callbackData(diff).build();
            LinkedList<InlineKeyboardButton> row = new LinkedList<>(); row.add(btn);
            keyboard.add(row);
        }
        return InlineKeyboardMarkup.builder().keyboard(keyboard).build();
    }

    // Keyboard for "Next Problem" button.
    private InlineKeyboardMarkup getNextProblemKeyboard() {
        InlineKeyboardButton nextBtn = InlineKeyboardButton.builder().text("Next Problem").callbackData("next").build();
        LinkedList<LinkedList<InlineKeyboardButton>> keyboard = new LinkedList<>();
        LinkedList<InlineKeyboardButton> row = new LinkedList<>(); row.add(nextBtn);
        keyboard.add(row);
        return InlineKeyboardMarkup.builder().keyboard(keyboard).build();
    }

    // Keyboard for post-completion options.
    private InlineKeyboardMarkup getPostCompletionKeyboard(UserSession session) {
        LinkedList<LinkedList<InlineKeyboardButton>> keyboard = new LinkedList<>();
        if (!session.difficulty.equals("Hard")) {
            InlineKeyboardButton incBtn = InlineKeyboardButton.builder().text("Increase Difficulty").callbackData("increase").build();
            LinkedList<InlineKeyboardButton> row1 = new LinkedList<>(); row1.add(incBtn);
            keyboard.add(row1);
        }
        InlineKeyboardButton changeBtn = InlineKeyboardButton.builder().text("Change").callbackData("change").build();
        LinkedList<InlineKeyboardButton> row2 = new LinkedList<>(); row2.add(changeBtn);
        keyboard.add(row2);
        return InlineKeyboardMarkup.builder().keyboard(keyboard).build();
    }

    // Helper method to send a message with an optional inline keyboard.
    private void sendMessage(long chatId, String text, InlineKeyboardMarkup keyboard) {
        SendMessage msg = SendMessage.builder()
                .chatId(String.valueOf(chatId))
                .text(text)
                .replyMarkup(keyboard)
                .build();
        try { execute(msg); } catch (TelegramApiException e) { e.printStackTrace(); }
    }

    // Overloaded method to send a plain text message.
    private void sendMessage(long chatId, String text) {
        sendMessage(chatId, text, null);
    }

    @Override
    public String getBotUsername() { return "DSAFORGE1bot"; }

    @Override
    public String getBotToken() { return "7060096650:AAG5iToBzc4qltj6PdE3iD6T7Ct8ecyQylo"; }

    // Inner class to track user session state.
    private static class UserSession {
        String username;
        String dataStructure;
        String difficulty;
        int problemIndex;
        SessionState state;

        UserSession() { reset(); }

        void reset() {
            username = null;
            resetInteractive();
        }

        void resetInteractive() {
            dataStructure = null;
            difficulty = null;
            problemIndex = 0;
            state = SessionState.WAITING_FOR_MENU;
        }
    }
}
