package com.ijse.hdse.AAD.service.impl;

import com.ijse.hdse.AAD.dto.SchoolDTO;
import com.ijse.hdse.AAD.entity.School;
import com.ijse.hdse.AAD.repository.SchoolRepository;
import com.ijse.hdse.AAD.service.SchoolService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class SchoolServiceImpl implements SchoolService {

    private final SchoolRepository schoolRepository;

    public SchoolServiceImpl(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    @Override
    public void saveSchool(SchoolDTO schoolDTO) {
        log.info("Execute method saveSchool() dto{}",schoolDTO);
        try{

            School school = new School();

            school.setSchoolName(schoolDTO.getSchoolName());
            school.setLocation(schoolDTO.getLocation());

            schoolRepository.save(school);

        }catch (Exception e){
            log.error("Error in saveSchool"+e.getMessage());
            throw e;
        }
    }

    @Override
    public List<SchoolDTO> getAllSchools() {
        log.info("Execute method getAllSchools()");
        try{

            List<School> schoolList = schoolRepository.findAll();

            List<SchoolDTO> responseList = new ArrayList<>();

            for (School s : schoolList) {

                SchoolDTO dto = new SchoolDTO(s.getSchoolId(),s.getLocation(),s.getSchoolName());
                responseList.add(dto);
            }

            return responseList;

        }catch (Exception e){
            log.error("Error in getAllSchools"+e.getMessage());
            throw e;
        }
    }

    @Override
    public SchoolDTO getSchoolDetails(long schoolId) {
        log.info("Execute method getSchoolDetails() id{}",schoolId);
        try{

            Optional<School> optionalSchool = schoolRepository.findById(schoolId);
            if(!optionalSchool.isPresent())
                throw new RuntimeException("Sorry, related school is not found.");

            School school = optionalSchool.get();
            return new SchoolDTO(school.getSchoolId(), school.getSchoolName(), school.getSchoolName());

        }catch (Exception e){
            log.error("Error in getSchoolDetails"+e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateSchoolDetails(SchoolDTO schoolDTO) {
        log.info("Execute method updateSchoolDetails() dto{}",schoolDTO);
        try{

            Optional<School> optionalSchool = schoolRepository.findById(schoolDTO.getSchoolId());
            if(!optionalSchool.isPresent())
                throw new RuntimeException("Sorry, related school is not found.");

            School school = optionalSchool.get();
            school.setSchoolName(schoolDTO.getSchoolName());
            school.setLocation(schoolDTO.getLocation());

            schoolRepository.save(school);

        }catch (Exception e){
            log.error("Error in updateSchoolDetails"+e.getMessage());
            throw e;
        }
    }
}
