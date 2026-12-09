package com.expolearn;

import java.util.Scanner;

public class CountNoOfWordsInSentence {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");

		String str = sc.nextLine();
		
		int count = 0;

		if(!str.isEmpty()) {
		String[] words = str.split(" ");
		
		for(String word : words) {
			count++;
		}
		
		System.out.println("Total Number Of Words Are : " + count);
		}else
			System.out.println("String is Empty.");


	}
}
