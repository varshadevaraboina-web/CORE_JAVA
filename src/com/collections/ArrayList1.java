package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ArrayList1 {

	public static void main(String[] args) {

		Collection<String> first = new ArrayList<>();
		first.add("Varsha");

		Collection<String> last = new ArrayList<>();
		last.add("Devaraboina");

		Collection<String> fullName = new ArrayList<>();
		
		last.clear();
		fullName.addAll(first);
		fullName.addAll(last);
		//last.clear();
		System.out.println(fullName);
		
		System.out.println(fullName.contains("Varsha"));
		System.out.println(fullName.containsAll(first));
		System.out.println(fullName.isEmpty());
		System.out.println(fullName.equals(last));




	}

}
