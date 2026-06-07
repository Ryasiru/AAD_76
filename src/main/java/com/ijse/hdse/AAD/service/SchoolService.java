package com.ijse.hdse.AAD.service;

import com.ijse.hdse.AAD.dto.SchoolDTO;

import java.util.List;

public interface SchoolService {

    void saveSchool(SchoolDTO schoolDTO);

    List<SchoolDTO> getAllSchools();

    SchoolDTO getSchoolDetails(long schoolId);

    void updateSchoolDetails(SchoolDTO schoolDTO);

}
