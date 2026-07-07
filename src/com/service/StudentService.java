package com.service;

import java.util.ArrayList;

import com.dao.StudentDao;
import com.entity.Student;

public class StudentService {

	StudentDao dao=new StudentDao();
	
	public String saveStudent(Student s)
	{
		return dao.saveStudent(s);
	}
	
	public String updateStudent(Student s)
	{
		return dao.updateStudent(s);
	}
	
	public Student viewall(int id)
	{
		return dao.viewbyId(id);
	}
	
	public ArrayList<Student> getall()
	{
		return dao.getall();
	}
	public String deletebyid(int id)
	{
		return dao.deletebyid(id);
	}
	public String deleteall()
	{
		return dao.deleteall();
	}
	public ArrayList<Student> getMaleStudent()
	{
		ArrayList<Student> s1=new ArrayList<Student>();
		ArrayList<Student> student=dao.getall();
		for(Student s:student)
		{
			if(s.getGender().equals("male"))
			{
				s1.add(s);
			}
		}
	return s1;
	}
	public ArrayList<Student> getFemaleStudent()
	{
		ArrayList<Student> s1=new ArrayList<Student>();
		ArrayList<Student> student=dao.getall();
		for(Student s:student)
		{
			if(s.getGender().equals("female"))
			{
				s1.add(s);
			}
		}
	return s1;
	}
	
	public ArrayList<Student> studentStartWith(String l)
	{
		ArrayList<Student> s1=new ArrayList<Student>();
		ArrayList<Student> student=dao.getall();
		for(Student s:student)
		{
			if(s.getName().startsWith(l.toLowerCase()))
			{
				s1.add(s);
			}
		}
		return s1;
	}
}
