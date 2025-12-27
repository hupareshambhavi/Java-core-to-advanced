package com.example;

public class Abc2 extends Thread {
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println(i);
		}
	}
}
