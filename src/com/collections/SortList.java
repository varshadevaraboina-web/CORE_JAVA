package com.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortList {

	public static void main(String[] args) {

		List<Integer> List1=new ArrayList<>();
		List1.add(1);
		List1.add(3);
		List1.add(5);
		System.out.println("List1 Elements");
		System.out.println(List1);
		
		List<Integer> List2=new ArrayList<>();
		List2.add(2);
		List2.add(4);
		List2.add(6);
		System.out.println("List2 Elements");
		System.out.println(List2);
		
		List<Integer> List=new ArrayList<>();
		List.addAll(List1);
		List.addAll(List2);
		
		List.sort(Comparator.naturalOrder());
		System.out.println("Sorted List");
		System.out.println(List);
	}

}
