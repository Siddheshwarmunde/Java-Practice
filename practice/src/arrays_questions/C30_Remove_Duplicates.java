package arrays_questions;

import java.util.LinkedHashSet;

public class C30_Remove_Duplicates {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 4, 5, 4, 6 };
		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		for (int num : arr) {
			set.add(num);
		}

		System.out.println("without duplicates : " + set);
	}
}
