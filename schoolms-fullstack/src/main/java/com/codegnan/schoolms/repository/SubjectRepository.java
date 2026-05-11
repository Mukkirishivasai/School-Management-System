package com.codegnan.schoolms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codegnan.entity.Subject;


@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {

}
