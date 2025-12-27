import java.util.*;
class Abc{
	
	public static void main(String [] args){
		int a,b,c;
		Scanner scr=new Scanner(System.in);
		System.out.print("Enter a:");
		a=scr.nextInt();
		System.out.print("Enter b:");
		b=scr.nextInt();
		System.out.print("Enter c:");
		c=scr.nextInt();
		if(a>b && a>c){
			System.out.print("A is greater");
		}
		else if(b>a && b>c){
			System.out.print("B is greater");
		}
		else if(a==b && b==c){
			System.out.print("All are equal");
		}
		else{
			System.out.print("C is greater");
		}
		
	}
}