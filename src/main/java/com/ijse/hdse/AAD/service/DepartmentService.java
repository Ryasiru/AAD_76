package com.ijse.hdse.AAD.service;

import com.ijse.hdse.AAD.dto.DepartmentDTO;

import java.util.List;

public interface DepartmentService {

    void saveDepartment(DepartmentDTO departmentDTO);

    List<DepartmentDTO> getAllDepartments();

    DepartmentDTO updateDepartmentDetails(DepartmentDTO departmentDTO);
}
