package com.san.SpringJDBC.dao;

import java.util.List;

import javax.swing.tree.RowMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.san.SpringJDBC.model.Student;

@Repository

public class StudentDaoImplementation implements StudentDao {
    
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	//org.springframework.jdbc.core.RowMapper<Student> rowMapper=new BeanPropertyRowMapper<Student>(Student.class);(Implicit way)
	@Override
	public int insertStudent(Student student) {
	 String insertStudentData="INSERT INTO student(Student_Name, Student_Branch, Student_College) VALUES (?,?,?)";

		return jdbcTemplate.update(insertStudentData,student.getStudentName(),student.getStudentBranch(),student.getStudentCollege());
	}

	@Override
	public List<Student> getAllStudentData() {
		String getAllStudentData="Select * from student";
        return jdbcTemplate.query(getAllStudentData, new StudentRowMapperImplementation());		
	}

	@Override
	public int modifyStudentBranchById(Student student) {
		// TODO Auto-generated method stub
		String update="Update student set Student_Branch='MBBS'  where Student_Id=?";
		return jdbcTemplate.update(update,student.getStudentId());
		
	}

	@Override
	public int deleteAllStudentData() {
		// TODO Auto-generated method stub
		String delete="Delete from student";
		return jdbcTemplate.update(delete);

		
	}
	
}
