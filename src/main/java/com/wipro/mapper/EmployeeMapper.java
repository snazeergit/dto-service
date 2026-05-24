package com.wipro.mapper;

import com.wipro.dto.EmployeeRequestDTO;
import com.wipro.dto.EmployeeResponseDTO;
import com.wipro.dto.EmployeeSummaryDTO;
import com.wipro.entity.Employee;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

// This class is responsible for manually mapping between Employee entities and various DTOs.
@Component
public class EmployeeMapper {

    // Manual mapping method for EmployeeRequestDTO to Employee entity
    public Employee mapToEntity(EmployeeRequestDTO dto) {
        Employee employee = Employee.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .salary(dto.getSalary())
                .password((dto.getPassword()))
                .dateOfJoining(LocalDate.now())
                .build();
        return employee;
    }

    //Manual mapping methods for List<Employee> to List<EmployeeSummaryDTO>
    public List<EmployeeSummaryDTO> mapToSummaryDTO(List<Employee> emps) {
        return emps
                .stream()
                .map(emp -> EmployeeSummaryDTO.builder()
                        .id(emp.getId())
                        .name(emp.getName())
                        .email(emp.getEmail())
                        .build())
                .toList();
    }

    // Manual mapping method for Employee to EmployeeResponseDTO
    public EmployeeResponseDTO mapToResponseDTO(Employee emp) {
        return EmployeeResponseDTO.builder()
                .id(emp.getId())
                .name(emp.getName())
                .email(emp.getEmail())
                .department(emp.getDepartment())
                .dateOfJoining(emp.getDateOfJoining())
                .build();
    }

}
