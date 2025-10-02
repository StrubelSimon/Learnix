package io.strubel.learnix.controller;

import io.strubel.learnix.model.Quiz;
import io.strubel.learnix.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // ---- Quiz ----
    @PostMapping
    public Quiz createQuiz(@RequestBody Quiz quiz) {
        return quizService.createQuiz(quiz);
    }

    @GetMapping
    public List<Quiz> getAllQuizzes() {
        return quizService.getAllQuizzes();
    }

    @GetMapping("/{id}")
    public Quiz getQuizById(@PathVariable String id) {
        return quizService.getQuizById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Quiz updateQuiz(@PathVariable String id, @RequestBody Quiz quiz) {
        return quizService.updateQuiz(id, quiz);
    }

    @DeleteMapping("/{id}")
    public void deleteQuiz(@PathVariable String id) {
        quizService.deleteQuiz(id);
    }

    // ---- Fragen ----
    @PostMapping("/{quizId}/questions")
    public Quiz.Question addQuestion(@PathVariable String quizId, @RequestBody Quiz.Question question) {
        return quizService.addQuestion(quizId, question);
    }

    @PutMapping("/{quizId}/questions/{questionId}")
    public Quiz.Question updateQuestion(@PathVariable String quizId, @PathVariable String questionId,
            @RequestBody Quiz.Question question) {
        return quizService.updateQuestion(quizId, questionId, question);
    }

    @DeleteMapping("/{quizId}/questions/{questionId}")
    public void deleteQuestion(@PathVariable String quizId, @PathVariable String questionId) {
        quizService.deleteQuestion(quizId, questionId);
    }

    // ---- Antworten ----
    @PostMapping("/{quizId}/questions/{questionId}/answers")
    public Quiz.Answer addAnswer(@PathVariable String quizId, @PathVariable String questionId,
            @RequestBody Quiz.Answer answer) {
        return quizService.addAnswer(quizId, questionId, answer);
    }

    @PutMapping("/{quizId}/questions/{questionId}/answers/{answerId}")
    public Quiz.Answer updateAnswer(@PathVariable String quizId, @PathVariable String questionId,
            @PathVariable String answerId, @RequestBody Quiz.Answer answer) {
        return quizService.updateAnswer(quizId, questionId, answerId, answer);
    }

    @DeleteMapping("/{quizId}/questions/{questionId}/answers/{answerId}")
    public void deleteAnswer(@PathVariable String quizId, @PathVariable String questionId,
            @PathVariable String answerId) {
        quizService.deleteAnswer(quizId, questionId, answerId);
    }
}