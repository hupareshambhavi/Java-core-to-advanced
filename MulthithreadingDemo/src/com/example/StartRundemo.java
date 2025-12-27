package com.example;

public class StartRundemo extends Thread{
	public void run()
	{
		for(int i=0;i<5;i++) {
			System.out.println("Value of i is :"+i);
		}
		
	}
	public void start() {
		System.out.println("start method");//this will override run method
	}

	

}
