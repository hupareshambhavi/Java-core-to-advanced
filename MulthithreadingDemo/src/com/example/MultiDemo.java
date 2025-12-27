package com.example;

public class MultiDemo extends Thread {
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Value of I is:"+i);
		}
		
	}
	
	
	


	public static void main(String[] args) {
		MultiDemo d1=new MultiDemo();
		d1.start();
		MultiDemo d2=new MultiDemo();
		d2.start();
		MultiDemo d3=new MultiDemo();
		d3.start();
		
		

	}

}
