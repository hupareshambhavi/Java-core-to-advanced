import java.util.*;
class Pqr{
	String name;
	String city;
	double Salary;
	public void getinfo(){
		Scanner scr=new Scanner(System.in);
		System.out.print("Enter your name:");
		name=scr.nextLine();
		System.out.print("Enter your city:");
		city=scr.nextLine();
		System.out.print("Enter your Salary:");
		Salary=scr.nextDouble();
	}
	public void display()
	{
		System.out.println("Name is:"+name);
		System.out.println("City is:"+city);
		System.out.println("Salary is:"+Salary);
	}
}
class Xyz{
	public static void main(String [] args){
		Pqr p1=new Pqr();
		p1.getinfo();
		//p1.display();
		System.out.println("Program executed successfully");
	}
}