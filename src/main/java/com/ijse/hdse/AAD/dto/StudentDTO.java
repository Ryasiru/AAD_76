package com.ijse.hdse.AAD.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {

    private long studentId;
    private String firstName;
    private String LastName;
    private Date dob;
    private String address;

    private long schoolId;

    public StudentDTO(long studentId, String firstName, String lastName, Date dob, String address) {
        this.studentId = studentId;
        this.firstName = firstName;
        LastName = lastName;
        this.dob = dob;
        this.address = address;
    }
}
