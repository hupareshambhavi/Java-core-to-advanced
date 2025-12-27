class Demo{
	int id;
	String name;
	String city;
	float salary;
	void display(){
		System.out.println("Id is:"+id);
		System.out.println("Name is:"+name);
		System.out.println("City is:"+city);
		System.out.println("Salary is:"+salary);
	}
	public static void main(String [] args){
		Demo d1=new Demo();
		d1.display();
	}
	
}