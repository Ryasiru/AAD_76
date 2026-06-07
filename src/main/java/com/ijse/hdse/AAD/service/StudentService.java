package com.ijse.hdse.AAD.service;

import com.ijse.hdse.AAD.dto.StudentDTO;

import java.util.List;

public interface StudentService {

    void saveStudent(StudentDTO studentDTO);

    StudentDTO getStudentDetails(long studentId);

    List<StudentDTO> getAllStudents();

    void updateStudentDetail(StudentDTO studentDTO);
}
