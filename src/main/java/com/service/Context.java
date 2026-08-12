package com.service;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.Config;
import com.dao.StudentDAO;

public class Context {

	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		
		StudentDAO studentDAO = context.getBean(StudentDAO.class);
		
//		studentDAO.saveStudent();
		
//		studentDAO.getStudent();
		
//		studentDAO.updateStudent();
		
//		studentDAO.deleteStudent();
		
	}
}
