package com.expolearn;

import java.util.Scanner;

public class Swap2StringWithout3rdString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String 1 : ");

		String str1 = sc.next(); // abc

		System.out.println("Enter String 2 : ");

		String str2 = sc.next(); // xyz

		str1 = str1.concat(str2); // abcxyz 6

//		System.out.println("concat str1 : " + str1);

		str2 = str1.substring(0, str1.length() - str2.length()); // 0, 6-3 = 0, 3

		System.out.println("str2 : " + str2);

		str1 = str1.substring(str2.length(), str1.length()); // 3, 6

		System.out.println("str1 : " + str1);

		// a=10, b=20
		// a = a+b=10+20=30
		// b = a-b=30-20=10 & a= a-b = 30-10=20
	}
}
