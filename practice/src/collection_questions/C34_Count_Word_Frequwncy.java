package collection_questions;

import java.util.HashMap;
import java.util.Map;

public class C34_Count_Word_Frequwncy {
	public static void main(String[] args) {
		String sentence = "Java is fun and Java is powerful";
		String[] words = sentence.toLowerCase().split(" ");

		Map<String, Integer> map = new HashMap<>();
		for (String word : words) {
			map.put(word, map.getOrDefault(word, 0) + 1);
		}
		System.out.println("Word frequency : " + map);
	}
}
