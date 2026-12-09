package com.expolearn;

import java.util.Scanner;

public class FindFrequencyOfEachCharacterInString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");

		String str = sc.next();

		for (int i = 0; i < str.length(); i++) {

			if (str.charAt(i) == ' ') {

				continue;
			}

			int count = 0;

			boolean isDuplicate = false;

			for (int j = 0; j < i; j++) {

				if (str.charAt(i) == str.charAt(j)) {

					isDuplicate = true;

					break;
				}
			}

			if (isDuplicate) {

				continue;

			}
			for (int j = i; j < str.length(); j++) {

				if (str.charAt(i) == str.charAt(j)) {

					count++;

				}

			}
			System.out.println(str.charAt(i) + " = " + count);
		}
	}
}
