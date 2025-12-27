import java.util.*;
class Abc{
	
	public static void main(String [] args){
		void display()
		{
		System.out.println("Name is:"+name);
		System.out.println("City is:"+city);
		System.out.println("Salary is:"+Salary);
		
		
	}
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter your name:");
		String name=scr.nextLine();
		System.out.println("Enter your city:");
		String city=scr.nextLine();
		System.out.println("Enter your Salary:");
		double Salary=scr.nextDouble();
		Abc a1=new Abc();
		a1.display();
	}
	
	
	
	
 
}