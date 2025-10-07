package collection;

import java.util.HashMap;

public class Mapexample {

	public static void main(String[] args) {
		HashMap <String , Integer> hmap = new HashMap<>();
		
		hmap.put("one", 1);
		hmap.put("two", 2);
		hmap.put("three",3);
		hmap.put("four", 4);
		hmap.putIfAbsent("four", 5 );
		
		System.out.println(hmap);
		System.out.println(hmap.containsKey("two"));
		System.out.println(hmap.containsValue(4));
	   
	    System.out.println( hmap.get("five"));
	    System.out.println(  hmap.isEmpty());
	    
	    System.out.println(hmap.keySet());
	    System.out.println(hmap.values());
	    
	    hmap.replace("two", 7);
	    System.out.println(hmap);
	    
	    hmap.remove("four", 4);
	    System.out.println(hmap);
	  
		

	}

}
