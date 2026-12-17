package com.collections;

import java.util.ArrayList;
import java.util.List;

public class ListMethods {

	public static void main(String[] args) {
		
		List<Integer> l=new ArrayList<>();
		l.add(1);
		l.add(2);
		l.add(5);
		l.add(0,9);
		l.add(1,10);
		l.add(3,8);
		l.set(5, 100);
		l.set(0, 30);
		System.out.println(l.get(5));
		System.out.println(l);
		System.out.println(l.remove(0));
		System.out.println(l);
	}

}
