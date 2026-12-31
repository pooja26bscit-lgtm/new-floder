package com.markiva.model;

import java.util.Collections;
import java.util.List;

/**
 * Multiple-choice quiz question linked to a specific heritage lesson.
 */
public class QuizQuestion {
    private final String id;
    private final String lessonId;
    private final String prompt;
    private final List<String> options;
    private final int correctIndex;
    private final String explanation;

    public QuizQuestion(
            String id,
            String lessonId,
            String prompt,
            List<String> options,
            int correctIndex,
            String explanation) {
        if (correctIndex < 0 || correctIndex >= options.size()) {
            throw new IllegalArgumentException("correctIndex out of bounds for question " + id);
        }
        this.id = id;
        this.lessonId = lessonId;
        this.prompt = prompt;
        this.options = Collections.unmodifiableList(options);
        this.correctIndex = correctIndex;
        this.explanation = explanation;
    }

    public String getId() {
        return id;
    }

    public String getLessonId() {
        return lessonId;
    }

    public String getPrompt() {
        return prompt;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getExplanation() {
        return explanation;
    }
}
