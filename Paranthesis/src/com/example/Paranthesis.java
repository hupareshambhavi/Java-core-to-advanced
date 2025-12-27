package com.example;

class Paranthesis {
	String res="";
	int j=0;
	 String par(String a) {
		for(int i=0;i<a.length();i++) {
			if(a.charAt(i)==41) {
				j--;
			}
			if(j!=0) {
				res=res+a.charAt(i);
				
			}
			if(a.charAt(i)==40) {
				j++;
			}
			
			
		}
	    return res;
	}
	

}
class Test{
	public static void main(String[] args) {
		Paranthesis p=new Paranthesis();
		String x="(()())(())";
		System.out.println(p.par(x));
		
	}
}
