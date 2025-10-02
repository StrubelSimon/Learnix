package io.strubel.learnix.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "quizzes")
public class Quiz {
    @Id
    private String id = UUID.randomUUID().toString();;
    private String quiz;
    private String description;
    private List<Question> questions = new ArrayList<>();

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Question {
        private String id = UUID.randomUUID().toString();
        private String question;
        private String hint;
        private List<Answer> answers = new ArrayList<>();
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Answer {
        private String id = UUID.randomUUID().toString();
        private String answer;
        private boolean correct;
    }
}