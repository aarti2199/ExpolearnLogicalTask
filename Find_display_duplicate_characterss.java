package com.expolearn;

import java.util.Scanner;

public class Find_display_duplicate_characterss {

//	Intermediate Level – String Programs: Find and display duplicate characters in a string.

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");

		String str = sc.next();
		
		str = str.toLowerCase();

		System.out.println("Duplicate Characters Are : ");

		for (int i = 0; i < str.length(); i++) {

			for (int j = i + 1; j < str.length(); j++) {

				if (str.charAt(i) == str.charAt(j)) {
					
					System.out.println(str.charAt(i));
					
				}

			}

		}

	}

}
