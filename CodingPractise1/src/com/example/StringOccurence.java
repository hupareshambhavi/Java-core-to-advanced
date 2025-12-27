package com.example;

public class StringOccurence {
	public static void main(String[] args) {
		String p="abchjabhjhjabuioab";
		String q="hj";
		int cnt=0;
		for(int i=0;i<p.length()-1;i++) {
			for(int j=0;j<q.length()-1;j++) {
				if(p.charAt(i)==q.charAt(j) && p.charAt(i+1)==q.charAt(j+1)) {
					cnt++;
					
				}
				
			}
		}
		System.out.println("Result is:"+cnt);
	}

}
