package com.gks.quizapp.repo;

import com.gks.quizapp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Quizrepo extends JpaRepository<Quiz, Integer> {
}
