package com.example;
import java.util.*;
import java.math.*;
import java.util.Scanner;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.Random;

public class RSA {
	

	public static void main(String[] args) {
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter first prime number:");
		BigInteger p=scr.nextBigInteger();
		System.out.println("Enter second prime number:");
		BigInteger q=scr.nextBigInteger();
		BigInteger n=p.multiply(q);
		BigInteger n2=p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
		//BigInteger e= (BigInteger) Stream.generate((Supplier<? extends T>) n2) ;
		BigInteger e=generate(n2);
		BigInteger d=e.modInverse(n2);
		System.out.println("Encryption keys are:"+e+" "+n);
		System.out.println("Decryption keys are:"+d+" "+n);
		
		
		
	}
	private static BigInteger generate(BigInteger fiofn) {
		int y,intGCD;
		Random x=new Random();
		BigInteger e;
		do {
			y=x.nextInt(fiofn.intValue()-1);
			String z=Integer.toString(y);
			e=new BigInteger(z);
			BigInteger gcd=fiofn.gcd(e);
			intGCD=gcd.intValue();
			
		}
		while(y<=2 || intGCD!=1);
		return e;
		
		
		
	}
	
}
