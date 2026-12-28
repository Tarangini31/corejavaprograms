package com.fundamentals;

import java.util.Scanner;

public class VowelString {

	public static void main(String[] args) {
		System.out.println("enter a string");
		Scanner sc = new Scanner(System.in);
		String s = sc.next().toLowerCase();
		for (int i = 0; i < s.length(); i++) {

			char c = s.charAt(i);
			if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
				System.out.println("vowel " + c);
			} else {
				System.out.println("consonant " + c);
			}
		}
		sc.close();
	}
}
