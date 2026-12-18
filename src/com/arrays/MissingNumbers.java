package com.arrays;

import java.util.ArrayList;
import java.util.Collection;

public class MissingNumbers {

	public static void main(String[] args) {

		Collection<Integer> c = new ArrayList<>();
		c.add(1);
		c.add(2);
		c.add(4);
		c.add(5);
		c.add(8);
		for (int i = 1; i <= 10; i++) {

			c.contains(i);
			if (!c.contains(i)) {
				System.out.println(i);

			}

		}

	}

}
