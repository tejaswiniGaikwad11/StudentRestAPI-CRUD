package com.RestApi.StudMgmtRestApi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.RestApi.StudMgmtRestApi.entity.Student;
import com.RestApi.StudMgmtRestApi.repository.StudentRepository;

@Service
public class StudentService {
	
	private StudentRepository studentRepository;
	
	public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

	public List<Student> getAll(){
		return studentRepository.findAll();
		
	}
	
	public Student getStudId(int id) {
		return studentRepository.findById(id).get();
	}

	public void saveStudent(Student student) {
		studentRepository.save(student);
	}

	public Student getStudIdForUpdate(int id) {
		Student stud = studentRepository.findById(id).get();
		stud.setName("Snadip Gaikwad");
		studentRepository.save(stud);
		return stud;
	}
}
