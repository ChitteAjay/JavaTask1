package com.basicproblems;

public class timeConvertion {

	public static void main(String[] args) {

		int seconds=3672;
		int sectohrs=seconds/3600;
		System.out.println("hours:"+sectohrs);
		int a=seconds%3600;
		int sectomins=a/60;
		System.out.println("minutes :"+sectomins);
		int rem=a%60;
		System.out.println("seconds:"+rem);
	}

}
