package com.hi;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {

	public static void main(String[] args) {
		Map<Integer,String> m1=new HashMap<Integer,String>();
		m1.put(1,"Hello");
		m1.put(2,"Ram");
		m1.put(3,"Welcome");
		m1.put(4,"to");
		m1.put(5,"Pune");
		m1.put(null,"nullified");
		System.out.println(m1);
		m1.remove(4);
		System.out.println(m1);
	}

}
