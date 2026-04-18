package re.edu.ss9.service;

import re.edu.ss9.dto.request.DepartmentDTO;
import re.edu.ss9.entity.Department;

public interface DepartmentService {
    Department createDepartment(DepartmentDTO departmentDto);
    
}
