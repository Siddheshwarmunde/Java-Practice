package collection;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetExample {

	public static void main(String[] args) {
		LinkedHashSet <Integer> lhs = new LinkedHashSet<>();
		lhs.add(3);
		lhs.add(2);
		lhs.add(4);
		lhs.add(1);
		
		// System.out.println(lhs);
		
		lhs.remove(4);
		lhs.add(7);
		lhs.add(7);
		
		Iterator<Integer> it = lhs.iterator();
		while(it.hasNext()) {
			System.out.print(it.next() + ",");
		}
		

	}

}
