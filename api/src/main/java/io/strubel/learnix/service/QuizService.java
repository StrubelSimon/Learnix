package io.strubel.learnix.service;

import io.strubel.learnix.model.Quiz;
import io.strubel.learnix.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    // ---- Quiz ----
    public Quiz createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public Optional<Quiz> getQuizById(String id) {
        return quizRepository.findById(id);
    }

    public Quiz updateQuiz(String id, Quiz updated) {
        return quizRepository.findById(id).map(q -> {
            q.setQuiz(updated.getQuiz());
            q.setDescription(updated.getDescription());
            return quizRepository.save(q);
        }).orElseThrow(() -> new RuntimeException("Quiz not found"));
    }

    public void deleteQuiz(String id) {
        quizRepository.deleteById(id);
    }

    // ---- Fragen ----
    public Quiz.Question addQuestion(String quizId, Quiz.Question question) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
        quiz.getQuestions().add(question);
        quizRepository.save(quiz);
        return question;
    }

    public Quiz.Question updateQuestion(String quizId, String questionId, Quiz.Question updated) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        for (Quiz.Question q : quiz.getQuestions()) {
            if (q.getId().equals(questionId)) {
                q.setQuestion(updated.getQuestion());
                q.setHint(updated.getHint());
                quizRepository.save(quiz);
                return q;
            }
        }
        throw new RuntimeException("Question not found");
    }

    public void deleteQuestion(String quizId, String questionId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
        quiz.getQuestions().removeIf(q -> q.getId().equals(questionId));
        quizRepository.save(quiz);
    }

    // ---- Antworten ----
    public Quiz.Answer addAnswer(String quizId, String questionId, Quiz.Answer answer) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        for (Quiz.Question q : quiz.getQuestions()) {
            if (q.getId().equals(questionId)) {
                q.getAnswers().add(answer);
                quizRepository.save(quiz);
                return answer;
            }
        }
        throw new RuntimeException("Question not found");
    }

    public Quiz.Answer updateAnswer(String quizId, String questionId, String answerId, Quiz.Answer updated) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        for (Quiz.Question q : quiz.getQuestions()) {
            if (q.getId().equals(questionId)) {
                for (Quiz.Answer a : q.getAnswers()) {
                    if (a.getId().equals(answerId)) {
                        a.setAnswer(updated.getAnswer());
                        a.setCorrect(updated.isCorrect());
                        quizRepository.save(quiz);
                        return a;
                    }
                }
            }
        }
        throw new RuntimeException("Answer not found");
    }

    public void deleteAnswer(String quizId, String questionId, String answerId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        for (Quiz.Question q : quiz.getQuestions()) {
            if (q.getId().equals(questionId)) {
                q.getAnswers().removeIf(a -> a.getId().equals(answerId));
                quizRepository.save(quiz);
                return;
            }
        }
        throw new RuntimeException("Answer not found");
    }
}