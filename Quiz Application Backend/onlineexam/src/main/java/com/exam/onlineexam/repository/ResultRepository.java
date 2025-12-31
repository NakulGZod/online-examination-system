package com.exam.onlineexam.repository;
import java.util.List;
import com.exam.onlineexam.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByUserId(Long userId);

}
