package collection_questions;

import java.util.HashMap;

public class C36_Count_Occurrences {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 2, 3, 1 };
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int num : arr) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}
		System.out.println("Occurrences : " + map);
	}
}
