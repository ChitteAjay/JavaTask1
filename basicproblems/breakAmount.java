package com.basicproblems;

public class breakAmount {

	public static void main(String[] args) {
		
		int Amount=3700;
		int a=Amount/1000;
		System.out.println("1000s:"+a);
		int rem1=Amount%1000;
		int b=rem1/500;
		System.out.println("500s:"+b);
		int remaining=rem1%500;
		System.out.println("Remaining:"+remaining);
		
	}

}
