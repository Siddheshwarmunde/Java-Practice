
public class Demo8 {

	public static void main(String[] args) {
	
		int a = 5;
		int b = 2;
		
		int result = a++ + ++b + --a + a-- + b-- + b++ + ++b + --b;
		
	// result = 5 + 3 + 5 + 5 + 3 + 2 + 4 + 3
    // a =5/6/5/4/
    // b =2/3/2/3/4/3
		      
		
		// a++ → use then increase

		// ++a → increase then use

		// a-- → use then decrease

		// --a → decrease then use
				
	    System.out.println(result);
		System.out.println(a);
		System.out.println(b);
		
		System.out.println();
		System.out.println();
		         
		
		

	}

}
