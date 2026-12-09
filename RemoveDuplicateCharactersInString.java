package com.expolearn;

import java.util.Scanner;

public class RemoveDuplicateCharactersInString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");

		String str = sc.next(); // asds

		String string1 = "";

		boolean isDuplicate = false;

		for (int i = 0; i < str.length(); i++) {

			if (str.charAt(i) == ' ') {

				continue;
			}

			for (int j = 0; j < i; j++) {

				if (str.charAt(i) == str.charAt(j)) {

					isDuplicate = true;

				}
			}

			if (isDuplicate) {

				continue;

			}

			for (int j = i; j < str.length(); j++) {

				string1 = string1 + str.charAt(i);
				break;

			}

		}
		System.out.println("without duplicates : " + string1);
	}
}
