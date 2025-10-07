package collection;

import java.util.HashSet;
import java.util.Set;

public class SetExample {

	public static void main(String[] args) {
		// set
		// set cannot contain duplicate elements
		
		Set <String> animal = new HashSet<>();
		animal.add("dog");
		animal.add("cat");
		animal.add("tiger");
		animal.add("lion");
		animal.add("sam");
		
		
		 System.out.println(animal); // [cat, tiger, dog, lion, sam]
		 System.out.println(animal.size());
        animal.remove("cat");
		 System.out.println(animal.size());
	
		 
		
		

	}

}
