package re.edu.ss9.service.impl;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import re.edu.ss9.dto.request.DepartmentDTO;
import re.edu.ss9.entity.Department;
import re.edu.ss9.repository.DepartmentRepository;
import re.edu.ss9.service.DepartmentService;

@Service
@RequiredArgsConstructor

public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    
    @Override
    public Department createDepartment(DepartmentDTO departmentDTO){
        Department department = Department.builder()
            .name(departmentDTO.getName())
            .description(departmentDTO.getDescription())
            .build();

        return departmentRepository.save(department);
    }
}
