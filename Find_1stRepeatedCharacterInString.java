package com.expolearn;

import java.util.Scanner;

public class Find_1stRepeatedCharacterInString {

//	Intermediate Level – String Programs: Find the first repeated character in a string.
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");

		String str = sc.next();

		for (int i = 0; i < str.length(); i++) {

			if (str.charAt(i) == ' ') {

				continue;
			}

			boolean isDuplicate = false;

			for (int j = 0; j < i; j++) {

				if (str.charAt(i) == str.charAt(j)) {

					isDuplicate = true;

					break;
				}
			}

			if (isDuplicate) {

				System.out.println(str.charAt(i));
				break;
			}
		}

		
		
		
	}
	
	
}
