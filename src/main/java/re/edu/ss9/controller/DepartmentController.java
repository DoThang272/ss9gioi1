package re.edu.ss9.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import re.edu.ss9.dto.request.DepartmentDTO;
import re.edu.ss9.dto.response.ApiResponse;
import re.edu.ss9.entity.Department;
import re.edu.ss9.service.DepartmentService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(@Valid @RequestBody DepartmentDTO departmentDTO){
        
        Department department = departmentService.createDepartment(departmentDTO);


        ApiResponse<Department> response = ApiResponse.<Department>builder()
            .status(201)
            .message("Phòng ban được tạo thành công")
            .data(department)
            .build();

        return ResponseEntity.status(201).body(response);
    }    
}
