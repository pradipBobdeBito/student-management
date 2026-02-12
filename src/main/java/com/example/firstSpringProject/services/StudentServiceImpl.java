// StudentServiceImpl.java
package com.example.firstSpringProject.services;

import com.example.firstSpringProject.exception.ResourceNotFoundException;
import com.example.firstSpringProject.model.Student;
import com.example.firstSpringProject.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);
    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student createStudent(Student student) {
        logger.debug("Creating new student with email: {}", student.getEmailId());
        Student savedStudent = studentRepository.save(student);
        logger.info("Student created successfully with id: {}", savedStudent.getId());
        return savedStudent;
    }

    @Override
    public Page<Student> getAllStudents(Pageable pageable) {
        logger.info("Fetching students with pagination: {}", pageable);
        return studentRepository.findAll(pageable);
    }

    @Override
    public List<Student> getAllStudents() {
        logger.debug("Fetching all students without pagination");
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> getStudentById(Long studentId) {
        System.out.print("Fetching student with id:" + studentId);
        return studentRepository.findById(studentId);
    }

    @Override
    public Student updateStudent(Long studentId, Student studentDetails) {
        logger.info("Updating student with id: {}", studentId);
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        student.setFirstName(studentDetails.getFirstName());
        student.setLastName(studentDetails.getLastName());
        student.setEmailId(studentDetails.getEmailId());
        student.setDateOfBirth(studentDetails.getDateOfBirth());
        student.setAddress(studentDetails.getAddress());
        student.setPhoneNumber(studentDetails.getPhoneNumber());

        Student updatedStudent = studentRepository.save(student);
        logger.info("Student updated successfully with id: {}", studentId);
        return updatedStudent;
    }

    @Override
    public void deleteStudent(Long studentId) {
        logger.info("Deleting student with id: {}", studentId);
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));
        studentRepository.delete(student);
        logger.info("Student deleted successfully with id: {}", studentId);
    }
}