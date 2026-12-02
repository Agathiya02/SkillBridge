package com.skillbridge.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.skillbridge.entity.Student;
import com.skillbridge.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private final StudentService studentService;
	
	//Constructor injection
	public StudentController(StudentService studentService)
	{
		this.studentService = studentService;
	}
	
	@PostMapping
	public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student)
	{
		Student savedStudent = studentService.addStudent(student);
		return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Student>> getAllStudents()
	{
		
		return ResponseEntity.ok(studentService.getAllStudents());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable int id)
	{
		Student student = studentService.getStudentById(id);
		
		if(student == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(student);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable int id, @Valid @RequestBody Student student)
	{
		Student updatedStudent = studentService.updateStudent(id, student);
		
		if(updatedStudent == null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(updatedStudent);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable int id)
	{
		studentService.deleteStudent(id);
		
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/page")
	public ResponseEntity<Page<Student>> getStudents(
		@RequestParam(defaultValue = "0") int page,
		@RequestParam(defaultValue = "5") int size,
		@RequestParam(defaultValue = "id") String sortBy,
		@RequestParam(defaultValue = "asc") String direction)
	{
		Sort sort = direction.equalsIgnoreCase("desc")
				? Sort.by(sortBy).descending()
				: Sort.by(sortBy).ascending();
		
		Pageable pageable = PageRequest.of(page, size, sort);
		
		return ResponseEntity.ok(studentService.getStudents(pageable));
		
	}
	
	@GetMapping("/search/name")
	public ResponseEntity<Page<Student>> searchByName(
			@RequestParam String name,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		
		return ResponseEntity.ok(studentService.searchByName(name, pageable));
	}
	
	@GetMapping("/search/department")
	public ResponseEntity<Page<Student>> searchByDepartment(
			@RequestParam String department,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size)
	{
		Pageable pageable = PageRequest.of(page, size);
		
		return ResponseEntity.ok(studentService.searchByDepartment(department, pageable));
	}
}
