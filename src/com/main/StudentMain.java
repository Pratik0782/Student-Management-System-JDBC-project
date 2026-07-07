package com.main;

import java.util.ArrayList;
import java.util.Scanner;

import com.controller.StudentController;
import com.entity.Student;

public class StudentMain {

	public static void main(String[] args) {
		StudentController controller=new StudentController();
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.println("Enter Choice");
			System.out.println("1: Save Student");
			System.out.println("2: update student");
			System.out.println("3: View student by Id");
			System.out.println("4: View All Student");
			System.out.println("5: delete student by id");
			System.out.println("6: delete all student");
			System.out.println("7: Get Only Male Student");
			System.out.println("8: Get only Female student");
			System.out.println("9: Get Student whose name starts with");
			System.out.println("10:Exit");
			
			int ch=sc.nextInt();
			
			if(ch==1)
			{
				Student s=new Student();
				System.out.println("Enter Student RollNo");
				int rollno=sc.nextInt();
				System.out.println("ENter Name");
				String nm=sc.next();
				System.out.println("Enter Email");
				String email=sc.next();
				System.out.println("Enter Mobile No");
				String mobno=sc.next();
				System.out.println("Enter Address");
				String address=sc.next();
				System.out.println("Enter Gender");
				String gender=sc.next();
				
				
				s.setRollno(rollno);
				s.setName(nm);
				s.setEmail(email);
				s.setMobno(mobno);
				s.setAddress(address);
				s.setGender(gender);
			
				
				String msg=controller.saveStudent(s);
				System.out.println(msg);
			}
			else if(ch==2)
			{
				Student s=new Student();
				System.out.println("Enter Student RollNo to update");
				int rollno=sc.nextInt();
				System.out.println("ENter Name");
				String nm=sc.next();
				System.out.println("Enter Email");
				String email=sc.next();
				System.out.println("Enter Mobile No");
				String mobno=sc.next();
				System.out.println("Enter Address");
				String address=sc.next();
				System.out.println("Enter Gender");
				String gender=sc.next();
				
				
				s.setRollno(rollno);
				s.setName(nm);
				s.setEmail(email);
				s.setMobno(mobno);
				s.setAddress(address);
				s.setGender(gender);
			
				
				String msg=controller.updateStudent(s);
				System.out.println(msg);
			}
			else if(ch==3)
			{
				System.out.println("Enter Roll no to view");
				int roll=sc.nextInt();
				Student s=controller.viewall(roll);
				System.out.println("ROll No  : "+s.getRollno());
				System.out.println("Name     : "+s.getName());
				System.out.println("Email    : "+s.getEmail());
				System.out.println("Mobile No: "+s.getMobno());
				System.out.println("Address  : "+s.getAddress());
				System.out.println("Gender    : "+s.getGender());
			}
			else if(ch==4)
			{
				ArrayList<Student> student=controller.getall();
			    for(Student s:student)
			    {
			    	System.out.println("Roll No  : "+s.getRollno());
					System.out.println("Name     : "+s.getName());
					System.out.println("Email    : "+s.getEmail());
					System.out.println("Mobile No: "+s.getMobno());
					System.out.println("Address  : "+s.getAddress());
					System.out.println("Gender    : "+s.getGender());
					System.out.println("==============================");
			    }
			}
			else if(ch==5)
			{
				System.out.println("Enter Roll number of student to delete");
				int roll=sc.nextInt();
				String msg=controller.deletebyid(roll);
				System.out.println(msg);
			}
			else if(ch==6)
			{
				String msg=controller.deleteall();
				System.out.println(msg);
			}
			else if(ch==7)
			{
				ArrayList<Student >student=controller.getMaleStudent();
				for(Student s:student)
				{
					System.out.println("Roll No  : "+s.getRollno());
					System.out.println("Name     : "+s.getName());
					System.out.println("Email    : "+s.getEmail());
					System.out.println("Mobile No: "+s.getMobno());
					System.out.println("Address  : "+s.getAddress());
					System.out.println("Gender    : "+s.getGender());
					System.out.println("==============================");
				}
			}
			else if(ch==8)
			{
				ArrayList<Student >student=controller.getFemaleStudent();
				for(Student s:student)
				{
					System.out.println("Roll No  : "+s.getRollno());
					System.out.println("Name     : "+s.getName());
					System.out.println("Email    : "+s.getEmail());
					System.out.println("Mobile No: "+s.getMobno());
					System.out.println("Address  : "+s.getAddress());
					System.out.println("Gender    : "+s.getGender());
					System.out.println("==============================");
				}
			}
			else if(ch==9)
			{
				System.out.println("Enter first letter to get student whose name starts with ");
				String l=sc.next();
				ArrayList<Student>  student=controller.studentNameStartsWith(l);
				for(Student s:student)
				{
					System.out.println("Roll No  : "+s.getRollno());
					System.out.println("Name     : "+s.getName());
					System.out.println("Email    : "+s.getEmail());
					System.out.println("Mobile No: "+s.getMobno());
					System.out.println("Address  : "+s.getAddress());
					System.out.println("Gender    : "+s.getGender());
					System.out.println("==============================");
				}
			}
			else if(ch==10)
			{
				System.out.println("Thank You!!!!");
				break;
			}
			else {
				System.out.println("Enter Correct Choice");
			}
		}
	}
}
