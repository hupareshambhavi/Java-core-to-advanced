package com.example;

public class PrimeNumber {
	void show() {
		int num=152;
		int temp=num;
		int sum=0;
		int n;
		int cnt=0;
		for(int i=0;i<3;i++) {
			n=num%10;
			sum=sum+n;
			//System.out.println(sum);
			for(int j=2;j<sum-1;j++) {
				if(sum%j==0) {
					cnt++;
					
				}	
				
			}
			if(cnt==0 && sum!=1) {
				System.out.println(sum);
			}
			num=num/10;
			sum=0;
		}
	}

}
