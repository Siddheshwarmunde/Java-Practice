package collection_questions;

import java.util.ArrayList;
import java.util.Collections;

public class C35_Sort_ArrayList {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(5);
		list.add(2);
		list.add(8);
		list.add(1);

		Collections.sort(list);

		System.out.println("Sorted arraylist : " + list);

	}
}
