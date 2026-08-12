package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.entity.Student;

import jakarta.transaction.Transactional;

@Component
@Transactional
public class StudentDAO {

	@Autowired
	SessionFactory sessionFactory;
	
	public void updateStudent() {
		Session session = getSession();
		Student student = session.find(Student.class, 2);
		student.setName("kvs");
		session.merge(student);
	}
	
	public void deleteStudent() {
		Session session = getSession();
		Student student = new Student(2,"","");
		session.remove(student);
	}
	

	public void saveStudent() {
		Session session = getSession();
		session.persist(new Student("kv","cse"));
		System.out.println("Inserted...");
	}
	
	public void getStudent() {
		Session session = getSession();
		Student student = session.find(Student.class, 2);
		System.out.println(student);
	}
	
	public Session getSession() {
		Session session = sessionFactory.getCurrentSession();
		return session;
		
	}
}
