package com.codegnan.service.impl;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codegnan.constants.ErrorCodes;
import com.codegnan.dto.request.StudentRequest;
import com.codegnan.dto.response.StudentResponse;
import com.codegnan.entity.Student;
import com.codegnan.exception.ResourceConflictException;
import com.codegnan.exception.ResourceNotFoundException;
import com.codegnan.repository.StudentRepository;
import com.codegnan.schoolms.repository.MarkRepository;
import com.codegnan.service.StudentService;
@Service
public class StudentServiceImpl implements StudentService {
   private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);
   private final StudentRepository studentRepository;
   private final MarkRepository markRepository;
   // Constructor Injection (No Lombok)
   public StudentServiceImpl(StudentRepository studentRepository,
                             MarkRepository markRepository) {
       this.studentRepository = studentRepository;
       this.markRepository = markRepository;
   }
   // ------------------------------------------------------------------
   // GET ALL STUDENTS
   // ------------------------------------------------------------------
   @Override
   @Transactional(readOnly = true)
   public List<StudentResponse> getAllStudents() {
       log.debug("Fetching all students");
       return studentRepository.findAll()
               .stream()
               .map(this::toStudentResponse)
               .collect(Collectors.toList());
   }
   // ------------------------------------------------------------------
   // GET STUDENT BY ID
   // ------------------------------------------------------------------
   @Override
   @Transactional(readOnly = true)
   public StudentResponse getStudentById(Integer studentId) {
       log.debug("Fetching student with id: {}", studentId);
       return toStudentResponse(findStudentorThrow(studentId));
   }
   // ------------------------------------------------------------------
   // CREATE STUDENT
   // ------------------------------------------------------------------
   @Override
   @Transactional
   public StudentResponse createStudent(StudentRequest request) {
       log.info("Creating new student: {} {}", request.getFirstName(), request.getLastName());
       Student student = new Student();
       student.setFirstName(request.getFirstName().trim());
       student.setLastName(request.getLastName().trim());
       student.setEnrollmentYear(request.getEnrollmentYear());
       Student saved = studentRepository.save(student);
       log.info("Student created with id: {}", saved.getStudentId());
       return toStudentResponse(saved);
   }
   // ------------------------------------------------------------------
   // UPDATE STUDENT
   // ------------------------------------------------------------------
   @Override
   @Transactional
   public StudentResponse updateStudent(Integer studentId, StudentRequest request) {
       log.info("Updating student with id: {}", studentId);
       Student student = findStudentorThrow(studentId);
       student.setFirstName(request.getFirstName().trim());
       student.setLastName(request.getLastName().trim());
       student.setEnrollmentYear(request.getEnrollmentYear());
       Student updated = studentRepository.save(student);
       log.info("Student updated successfully with id: {}", studentId);
       return toStudentResponse(updated);
   }
   // ------------------------------------------------------------------
   // DELETE STUDENT
   // ------------------------------------------------------------------
   @Override
   @Transactional
   public void deleteStudent(Integer studentId) {
       log.info("Attempting to delete student with id: {}", studentId);
       Student student = findStudentorThrow(studentId);
       long markCount = markRepository.countByStudentStudentId(studentId);
       if (markCount > 0) {
           throw new ResourceConflictException(
                   ErrorCodes.STUDENT_HAS_MARKS,
                   "Cannot delete student with id " + studentId +
                   " - they have " + markCount + " associated mark record(s). " +
                   "Remove all marks for this student first."
           );
       }
       studentRepository.delete(student);
       log.info("Student with id {} deleted successfully", studentId);
   }
   // ------------------------------------------------------------------
   // FIND STUDENT OR THROW
   // ------------------------------------------------------------------
   @Override
   public Student findStudentorThrow(Integer studentId) {
       return studentRepository.findById(studentId)
               .orElseThrow(() -> new ResourceNotFoundException(
                       ErrorCodes.STUDENT_NOT_FOUND,
                       "Student with id " + studentId + " does not exist"
               ));
   }
   // ------------------------------------------------------------------
   // ENTITY → DTO
   // ------------------------------------------------------------------
   private StudentResponse toStudentResponse(Student student) {
       String fullName = student.getFirstName() + " " + student.getLastName();
       return new StudentResponse(
               student.getStudentId(),
               student.getFirstName(),
               student.getLastName(),
               student.getEnrollmentYear(),
               fullName
       );
   }
 
   
}

