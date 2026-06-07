package com.ijse.hdse.AAD.controller;

import com.ijse.hdse.AAD.dto.DepartmentDTO;
import com.ijse.hdse.AAD.service.DepartmentService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String saveDepartment(@RequestBody DepartmentDTO departmentDTO){
        departmentService.saveDepartment(departmentDTO);
        return "department saved successfully...";
    }

    @GetMapping(value = "/all",produces = MediaType.APPLICATION_JSON_VALUE)
    public List<DepartmentDTO> getAllDepartments(){
        return departmentService.getAllDepartments();
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public DepartmentDTO updateDepartmentDetails(@RequestBody DepartmentDTO departmentDTO){
        return departmentService.updateDepartmentDetails(departmentDTO);
    }

}
