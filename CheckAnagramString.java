package com.expolearn;

import java.util.Arrays;
import java.util.Scanner;

public class CheckAnagramString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String1 : ");
		String str1 = sc.next();
		str1.toLowerCase();

		System.out.println("Enter String2 : ");
		String str2 = sc.next();
		str2.toLowerCase();

		if (str1 == null || str2 == null) {
			System.out.println("String is empty.");
		} else if ((str1.length()) == (str2.length())) {

			// convert string to char
			char[] ch1 = str1.toCharArray();
			char[] ch2 = str2.toCharArray();

			// sort

			Arrays.sort(ch1);
			Arrays.sort(ch2);

			if (Arrays.equals(ch1, ch2)) {
				System.out.println("Anagram");

			} else {
				System.out.println("Not Anagram");
			}

		}

	}
}
