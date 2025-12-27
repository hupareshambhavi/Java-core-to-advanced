package com.map;

import java.util.IdentityHashMap;

public class IdentityHashMap1 {
	public static void main(String[] args) {
		IdentityHashMap ihm=new IdentityHashMap();
		Integer i1=new Integer(10);//This allows duplicate keys
		Integer i2=new Integer(10);
		ihm.put(i1,"Sachin");
		ihm.put(i2,"Messi");
		System.out.println(ihm);
		
	}

}
