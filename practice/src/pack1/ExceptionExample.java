package pack1;

public class ExceptionExample {

	public static void main(String[] args) {
		
		// 1. example arithmetic exception
		
	/*	int num = 0;
		int num2 = 10;
		
		try {
			int result = num / num;
			System.out.println(result);
		}
		catch(ArithmeticException e){
			System.out.println("number can not divided by 0");
		}
		
		*/
		
		// 2. Array Index Out of Bound
		
		/*	int [] arr = {1,2,3,4,5};
		System.out.println(arr.length); // 5
	//	System.out.println(arr[6]); // Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 5

		try {
			System.out.println(arr[6]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Index 6 out of bounds for length 5");
		}
		*/
		// 3. Multiple catch block
	
		/*
		try {
			String str = null;
			System.out.println(str.length());
		}
		catch(ArithmeticException e) {
			System.out.println("arithmetic exception ocured");
		}
		catch(NullPointerException e) {
			System.out.println(" Cannot invoke \"String.length()\" because \"str\" is null");
		}
		
		*/
		
		
		/* 4. finally block
	        int a = 10;
	        int b = 0;
	   
	        
	      try {
	    	  int divison = a/b;
	      }
	      catch(ArithmeticException e) {
	    	  System.out.println("arithmetic exception occured : "+ e);
	      }
	      finally {
	    	  System.out.println("this block will execute anyway");
	      }
	
	  	*/
		
		// 5. throws exception
		
		
		
		
	}

}
