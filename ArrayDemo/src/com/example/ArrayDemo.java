package com.example;

public class ArrayDemo {
	private int id;
	private String name;
	private String city;
	public ArrayDemo() {
		
	}
	public ArrayDemo(int id,String name,String city)
	{
		this.id=id;
		this.name=name;
		this.city=city;
		
		
	}
	public int getid() {
		return id;
	}
	public void setid(int id) {
		this.id=id;
	}
	public String getname() {
		return name;
	}
	public void setid(String name) {
		this.name=name;
	}
	public String getcity() {
		return city;
	}
	public void setcity(String city) {
		this.city=city;
	}
	public String toString() {
		return "Arraydemo[id="+id+",Name=" + name + ",City=" + city +"]";
	}
	
	

}
