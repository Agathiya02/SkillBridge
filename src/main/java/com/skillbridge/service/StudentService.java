package com.skillbridge.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.skillbridge.entity.Student;
import com.skillbridge.exception.DuplicateStudentEmailException;
import com.skillbridge.exception.StudentNotFoundException;
import com.skillbridge.repository.StudentRepository;

@Service
public class StudentService {
	
	private final StudentRepository studentRepository;
	
	public StudentService(StudentRepository studentRepository)
	{
		this.studentRepository = studentRepository;
	}
	
	//adding students
	public Student addStudent(Student student)
	{
		 if (studentRepository.existsByEmail(student.getEmail())) {
		        throw new DuplicateStudentEmailException(
		                "Email already registered: " + student.getEmail());
		    }

		return studentRepository.save(student);
	}
	
	//retrieving all the students from the database
	public List<Student> getAllStudents()
	{
		return studentRepository.findAll();
	}
	
	//get student by ID
	public Student getStudentById(int id)
	{
		return studentRepository.findById(id).orElseThrow(() 
				-> new StudentNotFoundException(
						"Student ID not found" + id));
	}
	
	//update the student values

public Student updateStudent(int id, Student updatedStudent)
{
    Student existingStudent = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(
                    "Student ID not found: " + id));

    // Check whether the email belongs to another student
    if (studentRepository.existsByEmailAndIdNot(
            updatedStudent.getEmail(), id)) {

        throw new DuplicateStudentEmailException(
                "Email already registered by another student: "
                + updatedStudent.getEmail());
    }

    // Update student details
    existingStudent.setName(updatedStudent.getName());
    existingStudent.setEmail(updatedStudent.getEmail());
    existingStudent.setDepartment(updatedStudent.getDepartment());
    existingStudent.setYear(updatedStudent.getYear());

    return studentRepository.save(existingStudent);
}

	//delete student
	public void deleteStudent(int id)
	{
		Student existingStudent = studentRepository.findById(id)
				.orElseThrow(() -> new StudentNotFoundException(
						"Student ID not found" + id));
		studentRepository.delete(existingStudent);
	}
	
	public Page<Student> getStudents(Pageable pageable)
	{
		return studentRepository.findAll(pageable);
	}
	
	public Page<Student> searchByName(String name, Pageable pageable)
	{
		return studentRepository.findByNameContainingIgnoreCase(name, pageable);
	}
	
	public Page<Student> searchByDepartment(String department, Pageable pageable)
	{
		return studentRepository.findByDepartmentContainingIgnoreCase(department, pageable);
	}
}
