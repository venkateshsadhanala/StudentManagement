package com.StudentManagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagement.dao.StudentEntity;
import com.StudentManagement.repo.StudentRepo;
@Service
public class StudeneServiceImpl implements StudentService{
	
	@Autowired
	private StudentRepo repo;

	private StudeneServiceImpl(StudentRepo repo) {
		super();
		this.repo = repo;
	}

	@Override
	public StudentEntity CreateStudentData(StudentEntity student) {
		StudentEntity save = repo.save(student);
		return save;
	}

	@Override
	public StudentEntity StudentfindById(Integer id) {
		Optional<StudentEntity> byId = repo.findById(id);
		if(byId.isEmpty()) {
			throw new RuntimeException("Data not found");
		}
		StudentEntity studentEntity = byId.get();
		return studentEntity;
	}

	@Override
	public List<StudentEntity> StudentfindAll() {
		List<StudentEntity> allStudents=repo.findAll();
		return allStudents;
	}

	@Override
	public StudentEntity StudentDataUpdateById(StudentEntity student,Integer id) {
		Optional<StudentEntity> byId = repo.findById(id);
		if(byId.isEmpty()) {
			throw new RuntimeException("Data not found");
		}
		StudentEntity studentEntity = byId.get();
		return studentEntity;
	}

	@Override
	public void StudentDataDelete(Integer id) {
		repo.deleteById(id);
	}
}
