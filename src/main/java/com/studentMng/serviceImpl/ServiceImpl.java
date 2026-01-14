package com.studentMng.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentMng.entity.Student;
import com.studentMng.repository.Studentrepository;
import com.studentMng.service.StudentService;
@Service
public class ServiceImpl implements StudentService {

	@Autowired
	Studentrepository Studentrepository;
	
	@Override
	public List<Student> getAllStudents() {
		
		List<Student> list = Studentrepository.findAll();
		return list;
	}

}
