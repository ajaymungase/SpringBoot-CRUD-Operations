package com.example.demo;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;







@Controller
public class Mycontroller {
	
	@Autowired
	StudentService ss;
	
//-----------Home Page-------------------------------------------------------------------------------------------------	
	@GetMapping("/")
	public String home() 
	{
		return "home"; // home.jsp
	}
	
//------------Register New User------------------------------------------------------------------------------------------------
	@GetMapping("/register")
	public String register()
	{
		return "register";  // register.jsp
	}
	
//----------View Data on Page--------------------------------------------------------------------------------------------------	
	@GetMapping("/viewdata")
	public String viewdata(Model m)
	{
		List<Student> list = ss.getallstudents();
		m.addAttribute("list", list);
		return "viewdata";  // viewdata.jsp
	}
	
//----------Login Page--------------------------------------------------------------------------------------------------	
	@GetMapping("/login")
	public String login()
	{
		return "login";  // login.jsp
	}
	
//-----------Save Data-------------------------------------------------------------------------------------------------	
	@PostMapping("/saveform")
	public String saveform(@ModelAttribute Student s)
	{
		ss.registartion(s);
		return "redirect:/viewdata";
		
	}
	
//--------------Delete Record----------------------------------------------------------------------------------------------
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
		try{
			ss.delete(id);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return "redirect:/viewdata";
	}
	
//--------------------Edit Record----------------------------------------------------------------------------------------	
	@GetMapping("/profileedit/{id}")
	public String profileedit(@PathVariable Long id, Model m) {
	    Optional<Student> s = ss.getStudentsById(id);
	    m.addAttribute("student", s.get());
	    return "edit";   
	}
	
//-------------Save Record-----------------------------------------------------------------------------------------------	
	@PostMapping("/saveprofile/{id}")
	public String saveprofile(@PathVariable Long id, @ModelAttribute Student s) {
		ss.profileupdate(id,s);
		
		return "redirect:/viewdata";
	}
	
//------------------Update Records------------------------------------------------------------------------------------------	
	@GetMapping("/update/{id}")
	public String updateStudent(@PathVariable Long id, Model m) {
		Optional<Student> s = ss.getStudentsById(id);
		m.addAttribute("student", s.get());
		return "update";
	}
	
	@PostMapping("/update/{id}")
	public String updateStudent(@ModelAttribute Student student) {
	    ss.updateStudent(student);
	    return "redirect:/viewdata";
	}
	
//------------------Login Page------------------------------------------------------------------------------------------		
	@PostMapping("/logincheck")
	public String logincheck(@RequestParam String email,
			@RequestParam String password,
			HttpSession session) {
		try {
			Student s = ss.logincheck(email, password);
			session.setAttribute("user", s);  //Session Start
			
			return "redirect:/dashboard";
		
		}
		catch(Exception e) {
			System.out.println(e);
			
			return "redirect:/login";
		}
	}
	
	@GetMapping("/dashboard")
	public String dashboard(Model m, HttpSession session) {
		Student s = (Student) session.getAttribute("user");
		m.addAttribute("user",s);
		
		if(s == null) 
		{
			return "redirect:/login";
		}
		return "dashboard";  //dashboard.jsp
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
}


