package com.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapDemo1 {

	public static void main(String[] args) {
		HashMap hm=new HashMap();
		hm.put(10,"Ram");
		hm.put(20,"sham");
		hm.put(30,"abc");
		hm.put(40,"def");
		System.out.print(hm);
		
		Set s=hm.keySet();// To get key from map
		System.out.println(s);
		
		Collection c=hm.values();//To get values from map
		System.out.println(c);
		
		
		Set mapdata=hm.entrySet(); //Converts map into set
		System.out.println(mapdata);
		System.out.println(mapdata.getClass().getName());
		
		Iterator itr=mapdata.iterator();
		while(itr.hasNext()) {
			Map.Entry data=(Map.Entry) itr.next();
			System.out.println(data);
		}
		
		
	}
	
	
	
}
