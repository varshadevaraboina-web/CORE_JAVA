package com.arrays;

import java.util.Arrays;

public class Bubble1Sort {

	public static void main(String[] args) {
		int[] arr = { 4, 3, 6, 7, 6 };

		int temp = 0;
		
		for (int i = 0; i < arr.length - 1; i++) {
			int minIndex=i;
			for (int j = 1; j <arr.length+i; j++) {

				if (arr[j] > arr[minIndex]) {
					temp = arr[j];
					arr[j] = arr[minIndex];
					arr[minIndex] = temp;

				}
			}
		}
		System.out.println(Arrays.toString(arr));

	}

}
