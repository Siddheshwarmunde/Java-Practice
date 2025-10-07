package collection;

import java.util.HashSet;

public class HahSetExample {

	public static void main(String[] args) {
		
		HashSet <Integer> hashset1 = new HashSet<>();
		
		hashset1.add(1);
		hashset1.add(2);
		hashset1.add(3);
		hashset1.add(4);
		hashset1.add(5);
		
		 HashSet <Integer>  hashset2 = new HashSet<>();
		 
		    hashset2.add(1);
			hashset2.add(2);
			hashset2.add(6);
			hashset2.add(7);
			hashset2.add(8);
			
		hashset1.retainAll(hashset2);
	     System.out.println(hashset1.size());
		 System.out.println(hashset2.size());
		 System.out.println(hashset1);
		
		
	}

}
