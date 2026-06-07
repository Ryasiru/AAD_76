package com.ijse.hdse.AAD.controller;

import com.ijse.hdse.AAD.dto.StudentDTO;
import com.ijse.hdse.AAD.service.StudentService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String saveStudent(@RequestBody StudentDTO studentDTO){
        studentService.saveStudent(studentDTO);
        return "Student Saved...";
    }

    @GetMapping(value = "/{studentId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public StudentDTO getStudentDetail(@PathVariable long studentId){
        return studentService.getStudentDetails(studentId);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<StudentDTO> getAllStudents(){
        return studentService.getAllStudents();
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String updateStudent(@RequestBody StudentDTO studentDTO){
        studentService.updateStudentDetail(studentDTO);
        return "Student Updated...";
    }
}
