package com.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListInterface1 {

	public static void main(String[] args) {

		List<Integer> l=new ArrayList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		
		ListIterator<Integer> ltr=l.listIterator();
		System.out.println("Farward Direction");
		while(ltr.hasNext()) {
			System.out.println(ltr.next());
		}
		
		System.out.println();
		System.out.println("Backward Direction");
		while(ltr.hasPrevious()) {
			System.out.println(ltr.previous());
		}
	}

}
