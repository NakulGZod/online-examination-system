package com.exam.onlineexam.controller;

import com.exam.onlineexam.model.Question;
import com.exam.onlineexam.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.exam.onlineexam.model.Result;
import com.exam.onlineexam.repository.ResultRepository;

import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    private QuestionRepository questionRepository;

    @PostMapping
    public Question addQuestion(@RequestBody Question question) {
        return questionRepository.save(question);
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }
    @Autowired
    private ResultRepository resultRepository;

    @PostMapping("/submit")
    public Result submitExam(@RequestBody Map<Long, String> answers) {

        int score = 0;
        int total = answers.size();

        for (Map.Entry<Long, String> entry : answers.entrySet()) {
            Question question = questionRepository.findById(entry.getKey()).orElse(null);
            if (question != null && question.getCorrectAnswer().equals(entry.getValue())) {
                score++;
            }
        }

        Result result = new Result();
        result.setUserId(1L); // for now fixed
        result.setScore(score);
        result.setTotalQuestions(total);

        return resultRepository.save(result);
    }

}
