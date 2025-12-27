package com.exception;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Rst {

	public static void main(String[] args) {
		try {
			File file=new File("D:\\11Java\\Exception1\\src\\Seed");
			FileInputStream f1=new FileInputStream(file);
			System.out.println("File found");
			
			
		}
		catch(FileNotFoundException fs) {
			System.out.println("File not found");
		}

	}

}
