package com.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SecondLargestNumber {

	public static void main(String[] args) {

		List<Integer> l=new ArrayList<>();
		l.add(3);
		l.add(8);
		l.add(2);
		l.add(10);
		l.add(4);
		l.add(6);
		
		l.sort(Comparator.reverseOrder());
		System.out.println(l);
		System.out.println("Largest Number Form Collection");
		System.out.println(l.get(0));
		System.out.println("Second Largest Number Form Collection");
		System.out.println(l.get(1));
		
		
		
	}

}
