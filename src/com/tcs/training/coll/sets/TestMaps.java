package com.tcs.training.coll.sets;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class TestMaps {

	public static void main(String[] args) {

		
		HashMap<String,String> cc = new HashMap<>();
		
		cc.put("India","NewDelhi");
		cc.put("USA","Washington DC");
		cc.put("Japan","Tokyo");
		cc.put("China","Beijing");
		
		System.out.println("size of cc hashMap is:"+cc.size());
		
		cc.put("zcc", "Tokyo");
		System.out.println("size of cc hashMap is:"+cc.size());
		
		cc.put(null, null);
		System.out.println("size of cc hashMap is:"+cc);
		
		cc.put("hjhg", null);
		System.out.println("size of cc hashMap is:"+cc);
		
		String capital = cc.put("India", "NewDelhi");
		System.out.println(capital);
		System.out.println("size of cc hashMap is:"+cc.size());
		
		capital = cc.put("Brazil", "Rio");
		System.out.println(capital);
		
		System.out.println(cc.get("India"));
		
		System.out.println("Keys are:");
		Set<String> keys = cc.keySet();
		for(String key:keys) {
			System.out.println(key);
		}
		
		System.out.println("Values are:");
		Collection<String> values=cc.values();
		System.out.println(values);
		
		
		Set<Entry<String,String>> kv = cc.entrySet();
		System.out.println("kv key-values are:"+kv);
		
		Iterator<Entry<String,String>> it = kv.iterator();
		while(it.hasNext()) {
			Entry<String,String> entry = it.next();
			System.out.println("key and values are :");
			System.out.println(entry.getKey()+","+entry.getValue());
			
		}
		
		
	}

}
