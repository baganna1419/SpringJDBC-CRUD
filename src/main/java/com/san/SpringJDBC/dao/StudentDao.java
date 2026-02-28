package com.san.SpringJDBC.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.san.SpringJDBC.model.Student;

public interface StudentDao {

	public int insertStudent(Student student);

	public List<Student> getAllStudentData();

	public int modifyStudentBranchById(Student student);

	public int deleteAllStudentData();

}
