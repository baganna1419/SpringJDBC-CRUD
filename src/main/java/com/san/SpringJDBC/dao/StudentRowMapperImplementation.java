package com.san.SpringJDBC.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.san.SpringJDBC.model.Student;

public class StudentRowMapperImplementation implements RowMapper<Student> {

	@Override
	public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
		// TODO Auto-generated method stub
		Student student=new Student();
		student.setStudentId(rs.getInt("Student_Id"));
		student.setStudentName(rs.getString("Student_Name"));
		student.setStudentBranch(rs.getString("Student_Branch"));
		student.setStudentCollege(rs.getString("Student_College"));  
		return student;
	}

}
