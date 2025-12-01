package com.student.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.student.entity.Student;
import com.student.repo.StudentRepo;

@Component
public class StudentService {

	@Autowired
	StudentRepo sr;
	
	public List<Student> getAllStudents() {
	
	return 	(List<Student>) sr.findAll();
		
	}

	public Student getStudent(int sid) {
		
		return sr.findById(sid);
	}

	public String insertStudent(Student s) {
	
		if(s.getMarks() < 0 || s.getMarks() > 100) {
		    return "Marks must be between 0 and 100";
		}
		else
		{

		sr.save(s);
		
		return "insert student";	
		}
	}

	public String updateStudent(int sid, Student s) {
		

		if(sr.findById(sid)!=null) {
			
			if(s.getMarks()<0 || s.getMarks()>100)
			{
				  return "Marks must be between 0 and 100";
			}
			else
			{
			sr.save(s);
			return "success";
			}
		}
		else
		{
		return "failed";
	}
	}

	public String deleteStudent(int sid) {
		
		Student s = sr.findById(sid);
		if(s!=null) {
		sr.delete(s);
		return "Success";
		}
		return "not found";
	}
		
	
	

}
