package com.expolearn;

import java.util.Scanner;

public class RrmoveAllWhiteSpaces {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Statement : ");
		String str = sc.nextLine();

		if (str == null)
			System.out.println("String is empty.");
		else {
			String[] words = str.split(" ");
			
			for(String word : words) {
				System.out.print(word);
			}
		}
		
		
		
		
		
		
		
		
		
		
	}
}
