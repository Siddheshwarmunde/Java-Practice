package collection;

import java.util.TreeMap;

public class Treemapexample {

	public static void main(String[] args) {
		TreeMap<Integer, String> tmap = new TreeMap<>();
		tmap.put(1, "a");
		tmap.put(3, "c");
		tmap.put(4, "d");
		tmap.put(5, "e");
		tmap.put(2, "b");
		
		TreeMap<Integer, String> tmap1 = new TreeMap<>();
		
		tmap1.putAll(tmap);
		tmap1.putIfAbsent(6, "z");
	
		System.out.println(tmap);
		System.out.println(tmap1);
		System.out.println(tmap1.getOrDefault(7, "default"));
		tmap1.remove(5);
		System.out.println(tmap1);
		
		tmap1.replace(2, "zz");
		System.out.println(tmap1);
		
	
		
	}

}
