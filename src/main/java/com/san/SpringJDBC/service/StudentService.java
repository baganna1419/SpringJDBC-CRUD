package com.san.SpringJDBC.service;

import org.springframework.stereotype.Service;

import com.san.SpringJDBC.model.Student;

public interface StudentService {

	public void saveStudent();

	public void fetchStudentData();

	public void updateStudentBranchById();

	public void deleteStudentData();

}
