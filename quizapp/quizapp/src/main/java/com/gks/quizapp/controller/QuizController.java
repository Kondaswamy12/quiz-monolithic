package com.gks.quizapp.controller;

import com.gks.quizapp.model.QuestionWrapper;
import com.gks.quizapp.model.QuizDto;
import com.gks.quizapp.model.Response;
import com.gks.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    private QuizService quizService;

    @PostMapping("create")
    public Integer createQuiz(@RequestBody QuizDto quizDto) {
        return quizService.createQuiz(quizDto.getCategoryName(),quizDto.getNumQuestions(),quizDto.getTitle());
    }
    @PostMapping("getQuestions")
    public List<QuestionWrapper> getQuestions(@RequestBody Integer quizId){
        return quizService.getQuestions(quizId);
    }
    @PostMapping("submit/{quizId}")
    public Integer submit(@PathVariable Integer quizId,@RequestBody List<Response> responses){
        return quizService.getScore(quizId,responses);
    }
}
