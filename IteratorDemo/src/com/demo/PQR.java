package com.demo;
import java.util.ArrayList;
import java.util.*;
public class PQR {

	public static void main(String[] args) {
		// TODO Auto-generated method 

		    // Make a collection
		    LinkedList cars = new LinkedList();
		    cars.add("Volvo");
		    cars.add("BMW");
		    cars.add("Ford");
		    cars.add("Mazda");

		    // Get the iterator
		    Iterator it = cars.iterator();
		    while(it.hasNext()) {
		    	  System.out.println(it.next());
		    	}
		  }
		

	}


