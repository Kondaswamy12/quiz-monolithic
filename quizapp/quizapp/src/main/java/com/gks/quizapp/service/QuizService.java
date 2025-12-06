package com.gks.quizapp.service;

import com.gks.quizapp.model.QuestionWrapper;
import com.gks.quizapp.model.Quiz;
import com.gks.quizapp.model.Response;
import com.gks.quizapp.repo.Quizrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {
    @Autowired
    QuestionService questionService;
    @Autowired
    Quizrepo quizrepo;
    public Integer createQuiz(String categoryName, Integer numQuestions, String title) {
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questionService.getQuestionsForQuiz(categoryName, numQuestions));
        quizrepo.save(quiz);
        return quiz.getId();
    }

    public List<QuestionWrapper> getQuestions(Integer quizId) {
        return questionService.getQuestionsFromId(quizrepo.findById(quizId).get().getQuestionIds());
    }

    public Integer getScore(Integer quizId, List<Response> responses) {

        return questionService.getScore(responses);
    }
}
