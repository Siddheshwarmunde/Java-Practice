package collection_questions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class C36_Sort_HashMap_ByValue {
	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		map.put("A", 3);
		map.put("B", 1);
		map.put("C", 2);
		List<Map.Entry<String, Integer>> list = new ArrayList<Map.Entry<String, Integer>>(map.entrySet());

		list.sort(Map.Entry.comparingByValue());
		System.out.println("Sorted by values : " + list);
	}
}
