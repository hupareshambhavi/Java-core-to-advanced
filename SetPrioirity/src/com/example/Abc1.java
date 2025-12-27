package com.example;

public class Abc1 extends Thread {
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Value of i is:"+i);
		}
	}

}
