package collection;

import java.util.LinkedHashMap;

public class Linkedhashmapexample {

	public static void main(String[] args) {
		
		LinkedHashMap <Integer, String> lhmap = new LinkedHashMap<>();
		lhmap.put(1, "car");
		lhmap.put(30, "tempo");
		lhmap.put(40, "bulfox");
		lhmap.put(10, "bike");
		lhmap.put(20, "cycle");
	
		
		System.out.println(lhmap);
		System.out.println(lhmap.get(40));
		lhmap.replace(30, "rocket");
		System.out.println(lhmap);
		
		lhmap.remove(20);
		System.out.println(lhmap);
		

	}

}
