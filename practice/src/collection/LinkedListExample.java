package collection;

import java.util.*;

public class LinkedListExample {

	public static void main(String[] args) {
		
// ✅ Example 1: Managing a List of Fruits
		
	    // Add elements
		 // Add first and last
		  // Get elements
		  // Set new value
		// Remove by value, first and last
		// Other checks
		
		
		LinkedList <String> cars = new LinkedList<>();
		cars.add("bmw");
		cars.add("audi");
		cars.add("merc");
		cars.add("toyoto");
		cars.add("honda");
		cars.add("kia");
		cars.add("tata");
		cars.add("mahindra");
		cars.add("force");
		cars.add("sam");
		
		System.out.println(cars); // [bmw, audi, merc, toyoto, honda, kia, tata, mahindra, force, sam]
		System.out.println(cars.size()); // 10
		
		// add first
		cars.addFirst("fortuner"); 
		System.out.println(cars); // [fortuner, bmw, audi, merc, toyoto, honda, kia, tata, mahindra, force, sam]
		System.out.println(cars.size()); // 11
		
		// add last
		cars.addLast("lord alto");
		System.out.println(cars); // 	[fortuner, bmw, audi, merc, toyoto, honda, kia, tata, mahindra, force, sam, lord alto]
		System.out.println(cars.size()); // 12
		
		
		// get element
		
		System.out.println(cars.get(9)); // force
		System.out.println(cars.getFirst()); // fortuner
		System.out.println(cars.getLast()); // lord alto
		
		// Set new value
		
		cars.set(0, "tata punch"); // replace 0 th index and add new value
		System.out.println(cars); // [tata punch, bmw, audi, merc, toyoto, honda, kia, tata, mahindra, force, sam, lord alto]

		// remove by value
		// remove first
		// remove last
		
		
		cars.remove("bmw");
		cars.removeFirst();
		cars.removeLast();
		System.out.println(cars);
		
		// check contains
		
		System.out.println(cars.contains("bmw"));
		System.out.println("index of cars : " + cars.indexOf("honda"));
		System.out.println(cars.size());
		System.out.println(cars.isEmpty());
		cars.clear();
		System.out.println(cars);
		System.out.println(cars.isEmpty());
		
		System.out.println("---------------------------------------------------------------------");
		
		// ✅ Example 2: List of Subjects
		
		// // Add subjects
		 // Add first and last
		  // Replace
		 // Get elements
		 // Other methods
		
		
	//	✅ Example 3: Managing Student Names
		
		
		// ✅ Example 4: Numbers List (Integers)
		
		
		
		
	}

	
	}
	


