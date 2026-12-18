package com.fundamentals;

public class FindingValues {

	public static void main(String[] args) {
     int a=10;
     int b=5;
     int c=3;
     System.out.println("a value is:"+ a);
     System.out.println("b value is:"+ b);
     System.out.println("c value is:"+ c);

     int d=a++ + ++b *c-- - --a + b++*++c - a-- + --b*c++;
     System.out.println("d value is:"+ d);
     System.out.println("a value is:"+ a);
     System.out.println("b value is:"+ b);
     System.out.println("c value is:"+ c);
     
	}

}
