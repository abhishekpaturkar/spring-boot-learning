package com.abhishek.module11caching.dto;

import lombok.Data;

import java.io.Serializable;

// To store data in Redis cache we need to make it Serializable
@Data
public class EmployeeDto implements Serializable {
    private Long id;
    private String email;
    private String name;
    private Long salary;
}
