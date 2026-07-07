package com.entity;

public class Student {
 
	private int rollno;
	private String name;
	private String email;
	private String mobno;
	private String address;
	private String gender;
	
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobno() {
		return mobno;
	}
	public void setMobno(String mobno) {
		this.mobno = mobno;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getGender() {
		return gender;
	}
	
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Student(int rollno, String name, String email, String mobno, String address, String gender) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.email = email;
		this.mobno = mobno;
		this.address = address;
		this.gender = gender;
	}
	public Student() {
		super();
	}
}
