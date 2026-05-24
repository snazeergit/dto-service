package com.wipro.service;

import com.wipro.dto.EmployeeRequestDTO;
import com.wipro.dto.EmployeeResponseDTO;
import com.wipro.dto.EmployeeSummaryDTO;
import com.wipro.entity.Employee;
import com.wipro.exception.EmployeeNotFoundException;
import com.wipro.mapper.EmployeeMapper;
import com.wipro.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing Employee entities without using ModelMapper.
 * This implementation manually maps between entities and DTOs.
 * But actual mapping logic is moved to EmployeeMapper class to keep the service clean and focused on business logic.
 */
@Service
public class EmployeeServiceImpl implements IEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EmployeeMapper mapper;

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) {
        // Manual mapping from EmployeeRequestDTO to Employee entity
        Employee employee = mapper.mapToEntity(dto);
        // Save the employee entity to the database
        Employee saved = employeeRepository.save(employee);
        // Manual mapping from Employee entity to EmployeeResponseDTO
        return mapper.mapToResponseDTO(saved);
    }

    @Override
    public EmployeeResponseDTO getEmployee(Long id) {
        // Retrieve the employee entity from the database
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee with id " + id + " not found"));
        // Manual mapping from Employee entity to EmployeeResponseDTO
        return mapper.mapToResponseDTO(employee);
    }

    @Override
    public List<EmployeeSummaryDTO> getAllEmployees() {
        // Retrieve all employee entities from the database
        List<Employee> emps = employeeRepository.findAll();
        // Manual mapping from List<Employee> to List<EmployeeSummaryDTO>
        return mapper.mapToSummaryDTO(emps);
    }


}
