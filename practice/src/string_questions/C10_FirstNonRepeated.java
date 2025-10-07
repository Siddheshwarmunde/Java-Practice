package string_questions;

import java.util.HashMap;
import java.util.Map;

public class C10_FirstNonRepeated {
	public static void main(String[] args) {
		String str = "swiss";
		Map<Character, Integer> map = new HashMap<>();
		for (char c : str.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			if (entry.getValue() == 1) {
				System.out.println("first non repeated : " + entry.getKey());
				return;
			}
		}
		System.out.println("no unique character found");

	}
}
