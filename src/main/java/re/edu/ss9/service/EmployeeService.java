package re.edu.ss9.service;

import re.edu.ss9.dto.request.employeeRequestDto.EmployeeCreateDTO;
import re.edu.ss9.entity.Employee;

public interface EmployeeService {
    Employee createEmployee(EmployeeCreateDTO employeeCreateDTO);
}
