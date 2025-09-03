package com.RestApi.StudMgmtRestApi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.RestApi.StudMgmtRestApi.entity.Student;
import com.RestApi.StudMgmtRestApi.repository.StudentRepository;
import com.RestApi.StudMgmtRestApi.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	StudentRepository repo;
	@Autowired
	private StudentService studentService;
	
	//get all the students
	@GetMapping("/students")
	public List<Student> getAllStudents(){
		List<Student> students = studentService.getAll();
		return students;
	}

	//get particular student
	@GetMapping("/students/{id}")
		public Student getStudent(@PathVariable int id) {

			Student stud= studentService.getStudId(id);
			return stud;
		}
	
	//POST is typically used for creating new data in REST APIs
	@PostMapping("student/add")//Take the body of the HTTP request (the JSON payload) and map it into a Java object.
	@ResponseStatus(code=HttpStatus.CREATED)//changing status of postman 200 OK to created
		public void createStudent(@RequestBody Student student) { //@RequestBody is the bridge between your JSON request and your Java object
			studentService.saveStudent(student);
		}
	
	@PutMapping("student/update/{id}")
	public Student updateStudents(@PathVariable int id) {
		
		return studentService.getStudIdForUpdate(id);
		
	}
	
	
	
	
}
