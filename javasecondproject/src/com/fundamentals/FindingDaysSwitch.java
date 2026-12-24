package com.fundamentals;

import java.util.Scanner;

public class FindingDaysSwitch {

	public static void main(String[] args) {
		String yn;

		do {
			System.out.println("enter a number from 1 to 7");
			Scanner sc = new Scanner(System.in);
			int num = sc.nextInt();

			switch (num) {
			case 1 -> System.out.println("Monday");
			case 2 -> System.out.println("Tuesday");
			case 3 -> System.out.println("Wednesday");
			case 4 -> System.out.println("Thursday");
			case 5 -> System.out.println("Friday");
			case 6 -> System.out.println("Saturday");
			case 7 -> System.out.println("Sunday");
			default -> System.out.println("Enter a valid number");

			}
			System.out.println("do u want to continue type y for yes and n for no");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));
	}

}
