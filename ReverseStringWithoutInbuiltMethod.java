package com.expolearn;

import java.util.Scanner;

public class ReverseStringWithoutInbuiltMethod {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Statement : ");
		String str = sc.nextLine();

		if (str == null) {
			System.out.println("String is empty.");
		}

		
		for (int i = str.length() - 1; i >= 0; i--) {
			System.out.print(str.charAt(i));
		}
		
		//===========OR=============
		
//		char[] character = str.toCharArray();
//		for (int i = character.length - 1; i >= 0; i--) {
//			System.out.print(character[i]);
//		}
	}

}
