package com.tcs.training.coll.sets;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

public class TestMapsEmp {

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		HashMap<Integer,Employee> empMap = new HashMap<>();
		
		Employee e1=new Employee(101,"John",35000);
		Employee e2=new Employee(102,"William",65000);
		Employee e3=new Employee(103,"Don",80000);
		Employee e4=new Employee(103,"Don",80000);
		
		
		empMap.put(e1.getEmpNo(), e1);
		empMap.put(e2.getEmpNo(), e2);
		empMap.put(e3.getEmpNo(), e3);
		empMap.put(e4.getEmpNo(), e4);
		
		System.out.println(empMap);
		System.out.println(empMap.size());//duplication is not allowed hence size results as 3
		
		String sql = "select * from empMap where name= John Doe";
		
		String sql2 = "select * from empMap where empNo = 101";
		
		System.out.println("Keys are:");
		Set<Integer> keys = empMap.keySet();
		for(Integer key:keys) {
			System.out.println(key);
		}
		
		System.out.println("Values are:");
		Collection<Employee> values=empMap.values();
		System.out.println(values);
		
	System.out.println("--------------");

	
		Set<Entry<Integer, Employee>> kv = empMap.entrySet();
		System.out.println("kv key-values are:"+kv);
		
		Iterator<Entry<Integer, Employee>> it = kv.iterator();
		while(it.hasNext()) {
			Entry<Integer, Employee> entry = it.next();
			System.out.println("key and values are :");
			System.out.println(entry.getKey()+","+entry.getValue());
			
		}
	}
}
