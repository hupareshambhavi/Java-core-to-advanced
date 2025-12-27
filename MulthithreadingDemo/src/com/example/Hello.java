package com.example;

public class Hello extends Thread {
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Value is:"+i);
		}
		
	}

}
