package com.StudentManagement.service;

import java.util.List;

import com.StudentManagement.dao.StudentEntity;

public interface StudentService {
	
	public StudentEntity CreateStudentData(StudentEntity student);
	
	public StudentEntity StudentfindById(Integer id);
	
	public List<StudentEntity> StudentfindAll();
	
	public StudentEntity StudentDataUpdateById(StudentEntity student,Integer id);
	
	public void StudentDataDelete(Integer id);

}
