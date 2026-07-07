package com.controller;

import java.util.ArrayList;

import com.entity.Student;
import com.service.StudentService;

public class StudentController {

	StudentService service=new StudentService();
	
	public String saveStudent(Student s)
	{
		 return service.saveStudent(s);
	}
	public String updateStudent(Student s)
	{
		return service.updateStudent(s);
	}
	public Student viewall(int id)
	{
		return service.viewall(id);
	}
	public ArrayList<Student> getall()
	{
		return service.getall();
	}
	public String deletebyid(int id)
	{
		return service.deletebyid(id);
	}
	public String deleteall()
	{
		return service.deleteall();
	}
	public ArrayList<Student> getMaleStudent()
	{
		return service.getMaleStudent();
	}
	public ArrayList<Student> getFemaleStudent()
	{
		return service.getFemaleStudent();
	}
	public ArrayList<Student> studentNameStartsWith(String l)
	{
		return service.studentStartWith(l);
	}
}
