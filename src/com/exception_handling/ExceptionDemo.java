package com.exception_handling;

import java.util.Scanner;

public class ExceptionDemo {

	public static void main(String[] args) {

		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a value");
			int a = sc.nextInt();
			System.out.println("Enter b value");

			int b = sc.nextInt();

			int c = a / b;
			System.out.println(c);
			String str = "varsha";
			System.out.println(str.charAt(3));
			String s = null;
			System.out.println(s.toString());

		} catch (Exception e) {
			System.err.println(e.getMessage());
			System.err.println(e.toString());

			e.printStackTrace();

		}
		System.out.println("Hello!");
	}

}
