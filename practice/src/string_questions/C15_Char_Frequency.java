package string_questions;

import java.util.HashMap;
import java.util.Map;

public class C15_Char_Frequency {
	public static void main(String[] args) {
		String str = "automation";
		Map<Character, Integer> map = new HashMap<>();
		for (char c : str.toCharArray()) {
			if(c != ' ')
			map.put(c, map.getOrDefault(c, 0) + 1);
		}
		
		System.out.println("character frequencies : " + map);
		
	}
}
