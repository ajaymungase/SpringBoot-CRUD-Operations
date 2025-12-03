package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	@Autowired
	StudentRepo sr;
//-----------------Insert Data -------------------------------------------------------------------------------------------
	public void registartion(Student s) 
	{
		sr.save(s);  // Makes automatic Insert query
		
	}
//-----------------------View Data-------------------------------------------------------------------------------------
	public List<Student> getallstudents(){  // View Data
		return sr.findAll();  // generates query as Select * from student 
	}
//------------------------Delete Profile------------------------------------------------------------------------------------
	public void delete(Long id) { 		// Delete
		
		if(sr.existsById(id)) {
			sr.deleteById(id);
		}
		else {
			throw new RuntimeException("Id not found");
		}
	}
//-----------------------Edit Profile-------------------------------------------------------------------------------------
	public Optional<Student> getStudentsById(Long id) { 	// Edit
		return sr.findById(id) ;
	}
	
//--------------------------1st Update----------------------------------------------------------------------------------
	public Student updateStudent(Student student) {		// Update
		// TODO Auto-generated method stub
		return sr.save(student);
	}

	public Student update(Long id) {
		return sr.save(id);
	}
//------------------------------2nd option for update--------------------------------------------------------
	public  void profileupdate(Long id, Student s) {
		Student stud = sr.findById(id).orElseThrow(()-> new RuntimeException("Id not found"));
		stud.setFullname(s.getFullname());
		stud.setEmail(s.getEmail());
		stud.setPassword(s.getPassword());
		stud.setAddress(s.getAddress());
		sr.save(stud);
	}
//----------------------Login Page--------------------------------------------------------------------------------------
	public Student logincheck(String eamil, String Password) {
		Student s = sr.findByEmail(eamil).orElseThrow(()-> new RuntimeException("Email not found"));
		
		if(!s.getPassword().equals(Password)) {
			throw new RuntimeException("Password not found");
		}
		
		return s;
	}
}
