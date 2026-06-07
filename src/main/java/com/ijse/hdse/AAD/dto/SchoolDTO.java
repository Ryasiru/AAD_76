package com.ijse.hdse.AAD.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SchoolDTO {

    private long schoolId;
    private String location;
    private String schoolName;
}
