import java.util.*;
class Abc{
	    
	public static void main(String [] args){
		int i=1;
		int n;
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter no:");
		n=scr.nextInt();
		
		do{
			System.out.println("Value is:"+i);
			i++;
		}while(i<=n);
	}
}