package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ArrayLists {

    public static void main(String[] args) {

        Collection<Integer> c = new ArrayList<>();

        int evenCount = 0;
        int oddCount = 0;

        c.add(2);
        c.add(3);
        c.add(4);
        c.add(5);
        c.add(6);
        c.add(7);
        c.add(8);

        for (int n : c) {

            if (n % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even Numbers Count: " + evenCount);
        System.out.println("Odd Numbers Count: " + oddCount);
    }
}