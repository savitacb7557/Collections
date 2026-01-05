package com.tcs.training.coll.sets;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

//select * from Employee where name="John Doe";
//select * from Employee where empNo=101;
//select salary from Employee where empNo=102;


public class assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,Employee> empMap = new HashMap<>();
		
		Employee e1=new Employee(101,"John Doe",35000);
		Employee e2=new Employee(102,"William",65000);
		Employee e3=new Employee(103,"Don",80000);
		Employee e4=new Employee(103,"Don",80000);
		
		
		empMap.put(e1.getEmpNo(), e1);
		empMap.put(e2.getEmpNo(), e2);
		empMap.put(e3.getEmpNo(), e3);
		empMap.put(e4.getEmpNo(), e4);

		String sql = "Select * from empMap where eName=John Doe";
		String sql2 = "Select * from empMap where empNo = 101";
		
		
		String  lastCharName =sql.substring(sql.indexOf('=')+1,sql.lastIndexOf(""));
		System.out.println(lastCharName);

		Collection<Employee> emp=empMap.values();
		for(Employee ep : emp) {
		if(ep.getName().equals(lastCharName)) {
				System.out.println(ep);
			}
		}
	    
	    
		 int key1 = 101;
		    Employee value1 = empMap.get(key1); 		    
		    System.out.println("Details of employee 101 is:"+value1);
		    
		    int key2 = 102;
		    double salary = e2.getSalary();
		    System.out.println("salary of employee 102 is:"+salary);
	}

}
