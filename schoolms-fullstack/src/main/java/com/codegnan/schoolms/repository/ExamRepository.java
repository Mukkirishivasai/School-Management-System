package com.codegnan.schoolms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.entity.Exam;
@Repository
public interface ExamRepository extends JpaRepository<Exam, Integer> {

    List<Exam> findAllByOrderByExamDateDesc();
}
