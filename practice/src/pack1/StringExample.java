package pack1;

import java.util.Arrays;

public class StringExample {

	public static void main(String[] args) {
		
		String name = "siddheshwar";
	    String name2 = new String("yeshubh");
	    String name3 = "   sam   ";
	    String name4 = "ram,shyam,dam,tam";
	
		
		System.out.println(name); // siddheshwar
		System.out.println(name2); // yeshubh

		
		System.out.println(name.length()); // 11
		System.out.println(name.charAt(7)); // h
		
		System.out.println(name.substring(3, 9)); // dheshw
		System.out.println(name.substring(2)); // ddheshwar
		
		System.out.println(name.contains("war")); // true
		System.out.println(name.contains("raw")); // false

		
		System.out.println(name.equals("siddheshwar")); // true
		System.out.println(name.equals(name2)); // false
		
		System.out.println("----------------------------");
		
		System.out.println(name.equalsIgnoreCase(name2)); // false
		System.out.println(name.equalsIgnoreCase("siddheshwar")); // true
		
		System.out.println(name.toLowerCase()); // siddheshwar
		System.out.println(name.toUpperCase()); // SIDDHESHWAR
		
		System.out.println(name3.trim()); // sam
		
		System.out.println(name3.replace("m", "k")); //   sak  
		System.out.println(name3);
		
		System.out.println(name.indexOf("d")); // 2
		System.out.println(name.lastIndexOf("d")); // 3
		
		System.out.println(name.startsWith("sid")); // true
		System.out.println(name.startsWith("sied")); // false
		
		System.out.println(name.endsWith("war")); // true
		System.out.println(name.endsWith("wars")); // false
		
		System.out.println(name.isEmpty()); // false
		System.out.println(name4.split(" , "));
		
		String[] names = name4.split(",");
		System.out.println(Arrays.toString(names));
		
		System.out.println("---------------------------------------");
		
	String lang = "java";
	char [] chars = lang.toCharArray();
	
	for(char c : chars) {
		System.out.println(c);
	}

	System.out.println("---------------------------------------");
	
	String fruits = "apple,banana,grape";
	String [] parts = fruits.split(",");
	for(String s : parts) {
		System.out.println(s);
	}
		
	System.out.println("---------------------------------------");
	
	String line = "java is fucking easy";
	String [] word = line.split(" ");
	System.out.println(Arrays.toString(word));
	

	}

}
