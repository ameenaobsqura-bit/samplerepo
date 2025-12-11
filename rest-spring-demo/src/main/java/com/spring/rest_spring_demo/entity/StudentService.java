package com.spring.rest_spring_demo.entity;

public class StudentService {
	public StudentService(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}

	private final StudentRepository studentRepository;

}
