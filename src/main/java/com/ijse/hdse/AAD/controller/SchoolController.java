package com.ijse.hdse.AAD.controller;

import com.ijse.hdse.AAD.dto.SchoolDTO;
import com.ijse.hdse.AAD.service.SchoolService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "v1/schools")
public class SchoolController {

    private final SchoolService schoolService;

    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String saveSchool(@RequestBody SchoolDTO schoolDTO){
        schoolService.saveSchool(schoolDTO);
        return "School Saved....";
    }

    @GetMapping(value = "/{schoolId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public SchoolDTO getSchoolDetails(@PathVariable long schoolId){
        return schoolService.getSchoolDetails(schoolId);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<SchoolDTO> getAllSchools(){
        return schoolService.getAllSchools();
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String updateSchoolDetails(@RequestBody SchoolDTO schoolDTO){
        schoolService.updateSchoolDetails(schoolDTO);
        return "School Updated...";
    }
}