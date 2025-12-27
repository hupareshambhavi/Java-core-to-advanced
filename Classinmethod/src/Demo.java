
public class Demo {
	public void display() {
		System.out.println("This is outer class method");
		class InnerDemo{
			public void display1() {
				System.out.println("This is method inside class");
				
			}
		}
		InnerDemo d1=new InnerDemo();
		d1.display1();
	}
	
	

}
