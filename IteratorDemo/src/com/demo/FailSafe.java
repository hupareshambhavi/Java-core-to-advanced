package com.demo;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
public class FailSafe {
	public static void main(String[] args) {
		CopyOnWriteArrayList abc=new CopyOnWriteArrayList();
		abc.add(100);
		abc.add(200);
		abc.add(300);
		abc.add(400);
		abc.add(500);
		Iterator itr=abc.iterator();
		while(itr.hasNext())
		{
			System.out.print(itr.next());
			abc.add(99);
		}
		
		
	}

}
