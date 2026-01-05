package com.tcs.training.coll.sets;

import java.util.Comparator;

public class empComparator implements Comparator<Employee>{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	/*
	   @Override 
	   public int compare(Employee o1, Employee o2) {
	  if(o1.getEmpNo() < o2.getEmpNo()) 
		  return -1; 
	  else if(o1.getEmpNo() ==o2.getEmpNo()) 
		  return 0; 
	  else 
		  return 1; 
	  }*/
	   
		
	   @Override 
	   public int compare(Employee o1, Employee o2) {
	  if(o1.getName().compareTo(o2.getName()) < 0) 
		  return -1; 
	  else if(o1.getName().compareTo(o2.getName()) > 0) 
		  return 0; 
	  else 
		  return 1; 
	  }
	 
	 
	
	

}
