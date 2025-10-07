package arrays_questions;

import java.util.Arrays;

public class C32_Sort_Array_BubbleSort {
	public static void main(String[] args) {
		int[] arr = { 5, 2, 8, 1 };
		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = 0; j < arr.length - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		System.out.println("Sorted : " + Arrays.toString(arr));
	}
}
