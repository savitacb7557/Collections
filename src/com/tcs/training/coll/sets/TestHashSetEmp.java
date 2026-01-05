package com.tcs.training.coll.sets;

import java.util.HashSet;

public class TestHashSetEmp {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Employee e1=new Employee(101,"John",35000);
		Employee e2=new Employee(102,"William",65000);
		Employee e3=new Employee(103,"Don",80000);
		Employee e4=new Employee(103,"Don",80000);
		
		HashSet<Employee> empSet = new HashSet<>();
		empSet.add(e3);//checks an object of employee unique or not
		empSet.add(e2);
		empSet.add(e1);
		empSet.add(e4);
		empSet.add(e2);//it will not work as we already added e2 object once
		
		System.out.println(empSet);
		System.out.println("size of employee set is:" +empSet.size());
		
		System.out.println(empSet.contains(e2));
		System.out.println(empSet.contains(e4));
		
		
		

	}

}
