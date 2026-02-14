package com.kiran.practice.streams;

public class Employee{
	int id;
	String name;
	double salary;
	String city;
	String department;
	public Employee() {
		
	}
	public Employee(int id, String name, double salary, String city, String department) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.city = city;
		this.department = department;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", city=" + city + ", department="
				+ department + "]";
	}
	
}