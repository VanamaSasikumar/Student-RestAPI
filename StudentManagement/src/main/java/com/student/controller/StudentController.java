package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.student.entity.Student;
import com.student.services.StudentService;

@RestController
public class StudentController
{

	@Autowired
	StudentService ss;
	
	
	@GetMapping("/student")
	List<Student> getAllStudent()
	{
	return	ss.getAllStudents();
	}
	
	@GetMapping("/student/{id}")
	
	public ResponseEntity<?> getStudent(@PathVariable("id") int sid)
	{
		Student s = ss.getStudent(sid);
		
		if(s!=null)
		{
			return ResponseEntity.status(HttpStatus.OK).body(s);
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("student not found");
		
	}
	
	
	@PostMapping("/student")
	public ResponseEntity<?> insertStudent(@RequestBody Student s)
	{
		String result= ss.insertStudent(s);
		
		if(result.equals("Marks must be between 0 and 100"))
		{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
			
		}
		return ResponseEntity.status(HttpStatus.CREATED).body("Student inserted successfully");
	}
	
	@PutMapping("/student/{id}")
	public ResponseEntity<?> updateStudent(@PathVariable("id") int sid,@RequestBody Student s)
	{
		String result= ss.updateStudent(sid,s);
		
		if(result.equals("Marks must be between 0 and 100"))
		{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
		}
		else if(result.equals("success"))
		{
			return ResponseEntity.status(HttpStatus.OK).body(result);
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(" student not found -");
	}
	
	@DeleteMapping("/student/{id}")
	public ResponseEntity deleteStudent(@PathVariable("id") int sid)
	{
		String s = ss.deleteStudent(sid) ;
		
		if(s.equals("Success"))
		{
			return ResponseEntity.status(HttpStatus.OK).body("student detalis removed");
			
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
	}
}
