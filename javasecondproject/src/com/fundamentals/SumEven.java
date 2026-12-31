package com.fundamentals;

import java.util.Scanner;

public class SumEven {

	public static void main(String[] args) {
		System.out.println("enter a number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int Sum=s(n);
		
	
		System.out.println(Sum);
		

	}
	
	static int s(int n){
		int SumEven=0;
	for (int i = 2; i <= n; i++) {
		if(i%2==0)
		{
			SumEven=SumEven+i;
		}
		
	}
	return SumEven;
	}

}
