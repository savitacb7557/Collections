package com.tcs.training.coll.sets;

import java.util.HashSet;

public class TestHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashSet<Integer> ids=new HashSet<Integer>();
		
		ids.add(10);
		ids.add(55);
		ids.add(37);
		ids.add(05);
		ids.add(87);
		ids.add(37);
		ids.add(null);
		ids.add(null);
		
		System.out.println(ids);//randomly will gives the output
		System.out.println(ids.contains(40));//returns false, as ids set not contain 40 in that 
		System.out.println(ids.size());//results as 6 even though ids having 8elements now, but as set will allow only one null value and not allows duplication.
	
	Object data1[] = ids.toArray();
	
	for(Object obj:data1) {
		System.out.println(obj);
	}
	
	}

}
