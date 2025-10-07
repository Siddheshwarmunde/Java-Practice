package collection;

import java.util.*;

public class ArrayListExample {

	public static void main(String[] args) {
	// 1} example 1	
		// 1. Create array list
		
		ArrayList <String> list1 = new ArrayList<>();
		list1.add("bmw");
		list1.add("audi");
		list1.add("mercedes");
		
		System.out.println("list1 : " + list1);  // list1 : [bmw, audi, mercedes]
		
		// 2. Add at index
		
        list1.add(0, "toyota");
        System.out.println("new inserted using index at 0 : " + list1); // new inserted using index at 0 : [toyota, bmw, audi, mercedes]
        
        // 3. get element from index
        
        String list = list1.get(2);
        System.out.println("get using indexx no , 2 : " + list); // get using index no , 2 : audi
        
        // 4. set element using index no
        
        list1.set(2, "rollys royace");
        System.out.println("modified list : " + list1); // modified list : [toyota, bmw, rollys royace, mercedes]
        
        // 5. Remove by index
        
        list1.remove(0);
        System.out.println("modifeid removed list : " + list1); // modifeid removed list : [bmw, rollys royace, mercedes]

        
        // 6. check if contains
     
        System.out.println("check is present ot not : "+ list1.contains("bmw")); // check is present ot not : true
        
        // 7. Size of list
        
        System.out.println("check size : " + list1.size()); // check size : 3
        
        // 8. iterrate using for each
        
        for(String list2 : list1) {
        	System.out.println(list2);  
        	
//        	bmw
//        	rollys royace
//        	mercedes

        }
        
        // 9. clear all elements
        
        list1.clear();
        System.out.println("list after clear  :" + list1); // list after clear  :[]
        
        // 10. add multiple item using loop
        
        for(int i = 1; i<= 5; i++) {
        	list1.add("item" + i);
        }
		
        System.out.println("loop after added using loop : " + list1);
        
        System.out.println("------------------------------------------------------------------------");
        
     // 2} ✅ Example 1: Basic String List Operations
        
        
        // // Check if a name exists
        // Remove a name
        // Get a name at index
        
        ArrayList <String> names = new ArrayList<>();
        names.add("sam");
        names.add("tam");
        names.add("john");
        
        System.out.println(names);
        
        System.out.println("check name john : " + names.contains("johsn"));
        
        System.out.println(names.get(1));
        
        names.remove(1);
        System.out.println(names);
        
        names.add(0, "bsa");
        System.out.println(names);
        
        System.out.println("------------------------------------------------------------------------");
        
        
        
     //   ✅ Example 2: Integer List with Index Operations
        
          // Add elements
         // Add at specific index
        // Remove by index
       // Set new value at index
        
        ArrayList <Integer> num = new ArrayList<>();
        num.add(10);
        num.add(20);
        num.add(30);
        num.add(40);
        num.add(50);
        
        System.out.println(num); // [10, 20, 30, 40, 50]
        
        num.add(5,60);
        System.out.println(num); // [10, 20, 30, 40, 50, 60]
        
        num.remove(4);
        System.out.println(num); // [10, 20, 30, 40, 60]

        num.set(4, 70);
        System.out.println(num);
        
        
        // ✅ Example 3: Using contains(), size(), and clear()

        // Check for presence
        // Size of list
       // Clear all elements
        
        ArrayList <String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("nasla");
        
        fruits.contains("apple");
        System.out.println(fruits.contains("apple"));
        
        System.out.println(fruits.size());
        
        fruits.clear();
        System.out.println(fruits);
       
        
        
        // ✅ Example 4: Iterate and Remove in Loop
        
        // Iterate using for-each
        // Remove a city
     // Check if list contains city
        
        ArrayList <String> cities = new ArrayList<>();
        cities.add("pune");
        cities.add("mumbai");
        cities.add("bangloare");
        cities.add("chenai");
        cities.add("noida");
        cities.add("delhi");
        cities.add("california");
        cities.add("shilong");
 System.out.println(cities);
 
 // iter rate using for each loop
 
 for(String city : cities) {
	 System.out.println(city);
 }
 
 
 System.out.println(cities.contains("delhi"));
 
 
 
 
 }
 
 
             
        
	}
	
	
	
	
	 


