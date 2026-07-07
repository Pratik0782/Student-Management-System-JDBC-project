package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.entity.Student;
import com.util.JdbcUtil;

public class StudentDao {

	Connection conn=JdbcUtil.jdbcconnection();
	
	public String saveStudent(Student s)
	{
		try {
			PreparedStatement pst=conn.prepareStatement("insert into student values(?,?,?,?,?,?)");
			pst.setInt(1,s.getRollno());
			pst.setString(2,s.getName());
			pst.setString(3,s.getEmail());
			pst.setString(4,s.getMobno());
			pst.setString(5,s.getAddress());
			pst.setString(6,s.getGender());
			pst.execute();
			
		} 
		catch (Exception e) {
			
			e.printStackTrace();
		}
		return "Student saved successfully";
	}
	
	public String updateStudent(Student s)
	{
		try {
			PreparedStatement pst=conn.prepareStatement("update student set name=?,email=?,mobno=?,address=?,gender=? where rollno=?");
			pst.setString(1,s.getName());
			pst.setString(2,s.getEmail());
			pst.setString(3,s.getMobno());
			pst.setString(4,s.getAddress());
			pst.setString(5,s.getGender());
			pst.setInt(6,s.getRollno());
			pst.execute();
		}
		catch (Exception e) {
			
			e.printStackTrace();
		}
		return "Student updated successfully";
	}
	
	public Student viewbyId(int id)
	{
		Student s=null;
		try {
			PreparedStatement pst=conn.prepareStatement("select *from student where rollno=?");
			pst.setInt(1, id);
			ResultSet rs=pst.executeQuery();
			while(rs.next())
			{
				int id1=rs.getInt("rollno");
				String name=rs.getString("name");
				String email=rs.getString("email");
				String mobno=rs.getString("mobno");
				String address=rs.getString("address");
				String gender=rs.getString("gender");
				
				 s=new Student(id1,name,email,mobno,address,gender);
				 
			}
			
		} 
		catch (Exception e) {
			
			e.printStackTrace();
		}
		return s;
		
	}
	
	public ArrayList<Student> getall()
	{
		Student s=null;
		ArrayList<Student> s1=new ArrayList<Student>();
		try {
			PreparedStatement pst=conn.prepareStatement("select *from student");
			ResultSet rs=pst.executeQuery();
			while(rs.next())
			{
				int id1=rs.getInt("rollno");
				String name=rs.getString("name");
				String email=rs.getString("email");
				String mobno=rs.getString("mobno");
				String address=rs.getString("address");
				String gender=rs.getString("gender");
				
				 s=new Student(id1,name,email,mobno,address,gender);
				 s1.add(s);
			}
		}
		catch (Exception e) {
			
			e.printStackTrace();
		}
		return s1;
	}
	public String deletebyid(int id)
	{
		try {
			PreparedStatement pst=conn.prepareStatement("delete from student where rollno=?");
			pst.setInt(1, id);
			pst.executeUpdate();
		} 
		catch (Exception e) {
			
			e.printStackTrace();
		}
		return "Student deleted successfully";
	}
	public String deleteall()
	{
		try {
			PreparedStatement pst=conn.prepareStatement("delete from student");
			pst.executeUpdate();
			} 
		catch (Exception e) {
			
			e.printStackTrace();
		}
		return "All Student deleted";
	}
	
}
