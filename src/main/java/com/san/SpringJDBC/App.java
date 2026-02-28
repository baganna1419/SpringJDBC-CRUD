package com.san.SpringJDBC;

import java.util.Arrays;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.san.SpringJDBC.config.StudentConfiguration;
import com.san.SpringJDBC.service.StudentService;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {

		ApplicationContext applicationContext=new AnnotationConfigApplicationContext(StudentConfiguration.class);

		StudentService studentService = applicationContext.getBean("studentServiceImplementation",StudentService.class);
		
		//studentService.saveStudent();
		
		//studentService.fetchStudentData();
		
		//studentService.updateStudentBranchById();
		
		studentService.deleteStudentData();
		
		
		
		
	}
}
