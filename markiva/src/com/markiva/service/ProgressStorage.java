package com.markiva.service;

import com.markiva.model.LearnerProgress;
import com.markiva.model.LearningClass;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Properties;

/**
 * Persists learner progress locally using standard Java Properties so Markiva works offline
 * without external dependencies.
 */
public class ProgressStorage {
    private static final String KEY_LEARNER_NAME = "learnerName";
    private static final String KEY_LEARNER_EMAIL = "learnerEmail";
    private static final String KEY_LEARNING_CLASS = "learningClass";
    private static final String KEY_LOGGED_IN = "loggedIn";
    private static final String KEY_TOTAL_XP = "totalXp";
    private static final String KEY_COMPLETED = "completedLessons";
    private static final String KEY_BOOKMARKED = "bookmarkedLessons";
    private static final String KEY_QUIZ_PREFIX = "quizScore.";

    private final Path storagePath;

    public ProgressStorage() {
        this(Paths.get(System.getProperty("user.home"), ".markiva", "progress.properties"));
    }

    public ProgressStorage(Path storagePath) {
        this.storagePath = storagePath;
    }

    public Path getStoragePath() {
        return storagePath;
    }

    public LearnerProgress load() {
        LearnerProgress progress = new LearnerProgress("Heritage Learner");
        if (!Files.exists(storagePath)) {
            return progress;
        }

        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(storagePath)) {
            props.load(in);
        } catch (IOException e) {
            return progress;
        }

        String name = props.getProperty(KEY_LEARNER_NAME);
        if (name != null && !name.isBlank()) {
            progress.setLearnerName(name);
        }
        progress.setLearnerEmail(props.getProperty(KEY_LEARNER_EMAIL, ""));
        try {
            String rawClass = props.getProperty(KEY_LEARNING_CLASS, LearningClass.MIDDLE.name());
            progress.setLearningClass(LearningClass.valueOf(rawClass));
        } catch (IllegalArgumentException ignored) {
            progress.setLearningClass(LearningClass.MIDDLE);
        }
        progress.setLoggedIn(Boolean.parseBoolean(props.getProperty(KEY_LOGGED_IN, "false")));

        String xpRaw = props.getProperty(KEY_TOTAL_XP, "0");
        try {
            progress.setTotalXp(Integer.parseInt(xpRaw.trim()));
        } catch (NumberFormatException ignored) {
            progress.setTotalXp(0);
        }

        parseCsvIds(props.getProperty(KEY_COMPLETED, "")).forEach(progress::markCompleted);
        parseCsvIds(props.getProperty(KEY_BOOKMARKED, "")).forEach(progress::addBookmark);

        for (String key : props.stringPropertyNames()) {
            if (key.startsWith(KEY_QUIZ_PREFIX)) {
                String lessonId = key.substring(KEY_QUIZ_PREFIX.length());
                try {
                    int score = Integer.parseInt(props.getProperty(key, "0").trim());
                    progress.recordQuizScore(lessonId, score);
                } catch (NumberFormatException ignored) {
                    // Ignore malformed score entries
                }
            }
        }
        return progress;
    }

    public void save(LearnerProgress progress) {
        Properties props = new Properties();
        props.setProperty(KEY_LEARNER_NAME, progress.getLearnerName());
        props.setProperty(KEY_LEARNER_EMAIL, progress.getLearnerEmail());
        props.setProperty(KEY_LEARNING_CLASS, progress.getLearningClass().name());
        props.setProperty(KEY_LOGGED_IN, String.valueOf(progress.isLoggedIn()));
        props.setProperty(KEY_TOTAL_XP, String.valueOf(progress.getTotalXp()));
        props.setProperty(KEY_COMPLETED, String.join(",", progress.getCompletedLessonIds()));
        props.setProperty(KEY_BOOKMARKED, String.join(",", progress.getBookmarkedLessonIds()));

        for (Map.Entry<String, Integer> entry : progress.getBestQuizScoresPercent().entrySet()) {
            props.setProperty(KEY_QUIZ_PREFIX + entry.getKey(), String.valueOf(entry.getValue()));
        }

        try {
            Path parent = storagePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            try (OutputStream out = Files.newOutputStream(storagePath)) {
                props.store(out, "Markiva Digital Learning Platform Progress");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to save Markiva learner progress to " + storagePath, e);
        }
    }

    private java.util.List<String> parseCsvIds(String raw) {
        java.util.List<String> ids = new java.util.ArrayList<>();
        if (raw == null || raw.isBlank()) {
            return ids;
        }
        for (String part : raw.split(",")) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                ids.add(trimmed);
            }
        }
        return ids;
    }
}
