package com.ijse.hdse.AAD.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaveOrderDTO {

    private double total;
    private String description;
    private long customerId;
}
