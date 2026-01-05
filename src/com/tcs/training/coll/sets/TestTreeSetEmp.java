package com.tcs.training.coll.sets;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class TestTreeSetEmp {

	public static void main(String[] args) {
		
		TreeSet<String> ts = new TreeSet<>();
		ts.add("hjjk");
		ts.add("hghj");
		ts.add("gfhgjh");
		ts.add("wrt");
		ts.add("Wrt");
		System.out.println(ts);
		
		// TODO Auto-generated method stub
		Employee e1=new Employee(101,"John",35000);
		Employee e2=new Employee(102,"William",65000);
		Employee e3=new Employee(103,"Don",80000);
		Employee e4=new Employee(103,"Don",80000);
		
		TreeSet<Employee> empSet = new TreeSet<>();
		empSet.add(e3);//checks an object of employee unique or not
		empSet.add(e2);
		empSet.add(e1);
		empSet.add(e4);
		empSet.add(e2);//it will not work as we already added e2 object once
		
		System.out.println(empSet);
		System.out.println("size of employee set is:" +empSet.size());
		
		System.out.println(empSet.contains(e2));
		System.out.println(empSet.contains(e4));
		
		Employee x = empSet.ceiling(e1);
		System.out.println(x);
		
		Set<Employee> descSet=empSet.descendingSet();
		System.out.println("seiling result is:"+descSet);
		
		Iterator<Employee> itr = empSet.descendingIterator();
		while(itr.hasNext()) {
			Employee emp=itr.next();
			System.out.println("iteration result is:"+emp);	
		}
		
		System.out.println("--------------");
		TreeSet<Employee> empSet2=new TreeSet<>(new empComparator());
		empSet2.add(e3);
		empSet2.add(e2);
		empSet2.add(e1);
		System.out.println(empSet2);
		

	}

}
