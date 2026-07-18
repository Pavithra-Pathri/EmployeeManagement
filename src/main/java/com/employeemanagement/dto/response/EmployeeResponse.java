/*
 * Created by Pavithra
 */

package com.employeemanagement.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class EmployeeResponse {

    private Long id;
    private String name;
    private String email;
    private String department;
    private String position;
    private BigDecimal salary;
    private LocalDate dateOfJoining;
}