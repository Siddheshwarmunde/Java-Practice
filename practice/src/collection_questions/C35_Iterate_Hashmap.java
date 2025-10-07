package collection_questions;

import java.util.HashMap;
import java.util.Map;

public class C35_Iterate_Hashmap {
	public static void main(String[] args) {
		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("java", 3);
		map.put("python", 2);   
		map.put("c++", 1);

		System.out.println("Using KeySet : ");

		for (String key : map.keySet()) {
			System.out.println(key + " -> " + map.get(key));
		}

		System.out.println("\nusing entrySet");

		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
	}
}
