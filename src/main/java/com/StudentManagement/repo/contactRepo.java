package com.StudentManagement.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudentManagement.dao.contactInformation;

@Repository
public interface contactRepo extends JpaRepository<contactInformation, Long>{

}
