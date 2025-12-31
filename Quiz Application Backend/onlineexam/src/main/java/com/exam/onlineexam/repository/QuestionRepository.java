package com.exam.onlineexam.repository;

import com.exam.onlineexam.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
