package com.demo;
import java.util.*;
public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList ll1=new LinkedList();
		ll1.add(100);
		ll1.add(200);
		ll1.add(300);
		ll1.add(400);
		ll1.add(500);
		Iterator itr=ll1.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		

	}

}
