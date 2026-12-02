package com.skillbridge.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.skillbridge.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>
{	
	Page<Student> findByNameContainingIgnoreCase(String name, Pageable pageable);
	Page<Student> findByDepartmentContainingIgnoreCase(String department, Pageable pageable);
	
	boolean existsByEmail(String email);
	
	boolean existsByEmailAndIdNot(String email, Integer id);	
}
