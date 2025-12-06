package com.gks.quizapp.service;

import com.gks.quizapp.model.Question;
import com.gks.quizapp.model.QuestionWrapper;
import com.gks.quizapp.model.Response;
import com.gks.quizapp.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepo questionRepo;

    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }
    public String addQuestion(Question question){
        questionRepo.save(question);
        return "success";
    }


    public List<Question> getCategory(String category) {
        return questionRepo.findByCategory(category);
    }

    public List<Integer> getQuestionsForQuiz(String categoryName, Integer numQuestions) {
        List<Integer> questions = questionRepo.findRandomQuestionsByCategory(categoryName, numQuestions);
        return questions;

    }

    public List<QuestionWrapper> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> questionWrappers = new ArrayList<>();
        for (Integer questionId : questionIds) {
            Question q = questionRepo.findById(questionId).get();

            QuestionWrapper question = new QuestionWrapper();
            question.setId(q.getId());
            question.setQuestionTitle(q.getQuestionTitle());
            question.setOption1(q.getOption1());
            question.setOption2(q.getOption2());
            question.setOption3(q.getOption3());
            question.setOption4(q.getOption4());
            questionWrappers.add(question);
        }
        return questionWrappers;
    }

    public Integer getScore(List<Response> responses) {
        Integer score=0;
        for (Response response : responses) {
            Question question = questionRepo.findById(response.getId()).get();
            if (response.getResponse().equals(question.getRightAnswer())) {
                score++;
            }
        }
        return score;
    }
}
