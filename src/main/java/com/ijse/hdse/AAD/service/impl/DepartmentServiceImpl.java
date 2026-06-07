package com.ijse.hdse.AAD.service.impl;

import com.ijse.hdse.AAD.dto.DepartmentDTO;
import com.ijse.hdse.AAD.entity.Department;
import com.ijse.hdse.AAD.repository.DepartmentRepository;
import com.ijse.hdse.AAD.service.DepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }


    @Override
    public void saveDepartment(DepartmentDTO departmentDTO) {
        log.info("Execute method saveDepartment() dto{}",departmentDTO);
        try{

            Department department = new Department();
            department.setDepartmentName(departmentDTO.getDepartmentName());
            department.setDepartmentLocation(departmentDTO.getDepartmentLocation());

            departmentRepository.save(department);

            log.info("Department Saved Successfully...");

        }catch (Exception e){
            log.error("Error in method saveDepartment() :" + e.getMessage());
            throw e;
        }
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        log.info("Execute method getAllDepartments()");
        try{

           List<DepartmentDTO> responseList = new ArrayList<>();

           List<Department> departmentList = departmentRepository.findAll();

            for (Department department:departmentList) {
                DepartmentDTO dto = new DepartmentDTO();
                dto.setDepartmentName(department.getDepartmentName());
                dto.setDepartmentLocation(department.getDepartmentLocation());
                responseList.add(dto);
            }


            return responseList;

        }catch (Exception e){
            log.error("Error in getAllDepartments() :"+ e.getMessage());
            throw e;
        }
    }

    @Override
    public DepartmentDTO updateDepartmentDetails(DepartmentDTO departmentDTO) {
        log.info("Execute method updateDepartmentDetails() dto{}",departmentDTO);
        try{

            Optional<Department> optionalDepartment = departmentRepository.findById(departmentDTO.getDepartmentId());
            if(!optionalDepartment.isPresent())
                throw new RuntimeException("Sorry, related department is not found.");

            Department department = optionalDepartment.get();
            department.setDepartmentLocation(departmentDTO.getDepartmentLocation());
            department.setDepartmentName(departmentDTO.getDepartmentName());

            Department savedDepartment = departmentRepository.save(department);

            return new DepartmentDTO(savedDepartment.getDepartmentId(),
                    savedDepartment.getDepartmentName(), savedDepartment.getDepartmentLocation());

        }catch (Exception e){
            log.error("Error in updateDepartmentDetails() :"+ e.getMessage());
            throw e;
        }
    }
}
