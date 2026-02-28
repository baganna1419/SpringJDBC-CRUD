package com.san.SpringJDBC.service;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.san.SpringJDBC.dao.StudentDao;
import com.san.SpringJDBC.model.Student;

@Service
public class StudentServiceImplementation implements StudentService {
	@Autowired
	private StudentDao studentDao;
    private Scanner scanner=new Scanner(System.in);
	@Override
	public void saveStudent() {
       
		Student student=new Student();
		System.out.println(" Please Enter Student Data :");
	    System.out.println(" Enter Student Name :");
	    student.setStudentName(scanner.next());
	    System.out.println(" Enter Student Branch :");
	    student.setStudentBranch(scanner.next());
	    System.out.println(" Enter Student College :");
	    student.setStudentCollege(scanner.next());
	    int insertStudent = studentDao.insertStudent(student);
	    if(insertStudent>0) {
	    	System.out.println(" Data Stored Successfully...!!!!!");
	    }else {
	    	System.err.println("Please Try again");
	    }

	}
	@Override
	public void fetchStudentData() {
        List<Student> studentData = studentDao.getAllStudentData();
        int studentCount=0;
        if(!studentData.isEmpty()) {
        	for (Student student : studentData) {
        		System.out.println("Student ID "+student.getStudentId());
        		System.out.println("Student Name "+student.getStudentName());
        		System.out.println("Student Branch "+student.getStudentBranch());
        		System.out.println("Student College "+student.getStudentCollege());
        		studentCount++;
            	System.out.println("----------------*************************--------------"+studentCount);
			}
        }else {
        	System.out.println("***** NO STUDENT FOUND ****** ");
        }
	}

	public void updateStudentBranchById() {
		// TODO Auto-generated method stub
		Student student =new Student();
		System.out.println("Please Enter Student ID :");
		student.setStudentId(scanner.nextInt());
		boolean validId = check(student);
		if(validId) {
			int modifyStudentBranchById = studentDao.modifyStudentBranchById(student);
			if (modifyStudentBranchById>0) {
				System.out.println("Updated Successfully...!!!");
			}
		}else {
			System.err.println("Please Enter Valid Student Id");
		}
		
	}
	private boolean check(Student student) {
		List<Student> allStudentData = studentDao.getAllStudentData();
		for (Student student2 : allStudentData) {
			if(student2.getStudentId()==student.getStudentId()) {
				return true;
			}
		}
		return false;
	}
	@Override
	public void deleteStudentData() {
	     int data = studentDao.deleteAllStudentData();
	     if(data>0) {
	    	 System.out.println("  Deleted Successfully...!");
	     }
		
	}
	

}
