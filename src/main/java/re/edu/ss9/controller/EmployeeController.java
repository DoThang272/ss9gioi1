package re.edu.ss9.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import re.edu.ss9.dto.request.employeeRequestDto.EmployeeCreateDTO;
import re.edu.ss9.dto.response.ApiResponse;
import re.edu.ss9.entity.Employee;
import re.edu.ss9.service.EmployeeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(@Valid @RequestBody EmployeeCreateDTO employeeCreateDTO){
        Employee employee = employeeService.createEmployee(employeeCreateDTO);
        ApiResponse<Employee> response = ApiResponse.<Employee>builder()
            .status(201)
            .message("Nhân viên được tạo thành công")
            .data(employee)
            .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
}
