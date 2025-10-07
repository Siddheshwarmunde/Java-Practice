package collection;

import java.util.SortedMap;
import java.util.TreeMap;

public class Sortedmapexample {

	public static void main(String[] args) {
		
		SortedMap <Integer , String> smap = new TreeMap<>();
		smap.put(100, "hundred");
		smap.put(400, "four hundred");
		smap.put(500, "five hundred");
		smap.put(200, "two hundred");
		smap.put(300, "three hundred");
		
		
		System.out.println(smap);
		System.out.println(smap.firstKey());
		System.out.println(smap.lastKey());
		

	}

}
