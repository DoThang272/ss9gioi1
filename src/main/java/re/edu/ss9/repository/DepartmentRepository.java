package re.edu.ss9.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import re.edu.ss9.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    
}
