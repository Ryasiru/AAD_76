package com.ijse.hdse.AAD.service.impl;

import com.ijse.hdse.AAD.dto.StudentDTO;
import com.ijse.hdse.AAD.entity.School;
import com.ijse.hdse.AAD.entity.Student;
import com.ijse.hdse.AAD.repository.SchoolRepository;
import com.ijse.hdse.AAD.repository.StudentRepository;
import com.ijse.hdse.AAD.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    private final SchoolRepository schoolRepository;

    public StudentServiceImpl(StudentRepository studentRepository, SchoolRepository schoolRepository) {
        this.studentRepository = studentRepository;
        this.schoolRepository = schoolRepository;
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        log.info("Execute method saveStudent() dto{}",studentDTO);
        try{

            Student student = new Student();
            student.setFirstName(studentDTO.getFirstName());
            student.setLastName(studentDTO.getLastName());
            student.setDob(studentDTO.getDob());
            student.setAddress(studentDTO.getAddress());

            Optional<School> optionalSchool = schoolRepository.findById(studentDTO.getSchoolId());
            if (!optionalSchool.isPresent())
                throw new RuntimeException("Sorry, related school is not found.");

            School school = optionalSchool.get();
            student.setSchool(school);

            studentRepository.save(student);

        }catch (Exception e){
            log.error("Error in saveStudent "+e.getMessage());
            throw e;
        }
    }

    @Override
    public StudentDTO getStudentDetails(long studentId) {
        log.info("Execute method getStudentDetails() id{}",studentId);
        try{

            Optional<Student> optionalStudent = studentRepository.findById(studentId);
            if(!optionalStudent.isPresent())
                throw new RuntimeException("Related student is not found.");

            Student student = optionalStudent.get();
            return new StudentDTO(student.getStudentId(),student.getFirstName(),
                    student.getLastName(),student.getDob(),student.getAddress());

        }catch (Exception e){
            log.error("Error in getStudentDetails "+e.getMessage());
            throw e;
        }
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        log.info("Execute method getAllStudents()");
        try{

            List<Student> studentList = studentRepository.findAll();

            List<StudentDTO> responseList = new ArrayList<>();

            for(Student student : studentList){

                StudentDTO dto = new StudentDTO(student.getStudentId(),student.getFirstName(),
                        student.getLastName(),student.getDob(),student.getAddress());

                responseList.add(dto);
            }

            return responseList;

        }catch (Exception e){
            log.error("Error in getAllStudents "+e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateStudentDetail(StudentDTO studentDTO) {
        log.info("Execute method updateStudentDetail() dto{}",studentDTO);
        try{

            Optional<Student> optionalStudent = studentRepository.findById(studentDTO.getStudentId());
            if(!optionalStudent.isPresent())
                throw new RuntimeException("Sorry, related student is not found.");

            Student student = optionalStudent.get();
            student.setFirstName(studentDTO.getFirstName());
            student.setLastName(studentDTO.getLastName());
            student.setDob(studentDTO.getDob());
            student.setAddress(studentDTO.getAddress());

            studentRepository.save(student);

        }catch (Exception e){
            log.error("Error in updateStudentDetail "+e.getMessage());
            throw e;
        }
    }
}
