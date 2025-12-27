package com.example;

public class Sort1 {

	public static void main(String[] args) {
		int arr[]= {1,5,4,2,3};
		for(int i=0;i<5;i++) {
			for(int j=i+1;j<5;j++) {
				if(arr[i]<arr[j]){
					int temp=0;
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;	
					
				}
			}
			System.out.println(arr[i]);
		}
		
		
}
}



