package com.fundamentals;

public class Operators {

	int maths;
	int chemistrty;
	int physics;
	float totalMarks;
	float avgMarks;

	public static void main(String[] args) {
		Operators t = new Operators();
		t.values(100, 90, 80);
		System.out.println("total marks is:" + t.totalMarks);
		System.out.println("avarage marks is:" + t.avgMarks);
	}

	float values(int maths, int chemistrty, int physics) {
		totalMarks = maths + chemistrty + physics;
		avgMarks = totalMarks / 3;
		System.out.println("total marks is:" + totalMarks);
		System.out.println("avarage marks is:" + avgMarks);
		return (avgMarks);
	}
}
