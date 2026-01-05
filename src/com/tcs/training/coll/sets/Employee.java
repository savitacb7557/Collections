package com.tcs.training.coll.sets;

import java.util.Objects;

public class Employee implements Comparable<Employee>{

	private int empNo;
	private String name;
	private double salary;
	
	public Employee(int empNo,String name,double salary) {
		super();
		this.empNo = empNo;
		this.name = name;
		this.salary = salary;
	}

	public int getEmpNo() {
		return empNo;
	}

	public void setEmpNo(int empNo) {
		this.empNo = empNo;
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
	
	
	@Override
	public String toString() {
		return "Employee [employeeNumber=" + empNo + ", name=" + name + ", salary="
				+ salary + "]";
	}

	@Override
	public int hashCode() {
		final int prime=31;
		int result = 1;
		result = prime * result+empNo;
		result = prime * result + ((name == null)?0:name.hashCode());
		long temp;
		temp = Double.doubleToLongBits(salary);
		result = prime * result+(int)(temp^(temp>>> 32));
		return result;
		
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)//this means e1 for the firsttime, e2 for the second time and continues....
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return empNo == other.empNo && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}

	@Override
	public int compareTo(Employee o) {
		if(this.empNo <o.getEmpNo()) {//using this keyword as we are comparing this class(present class)
			return -1;
		}else if(this.empNo == o.getEmpNo()) {
			return 0;
		}else {
			return 1;
		}
	}
}
