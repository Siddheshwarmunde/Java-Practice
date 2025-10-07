package pack1;

public class Arithmetic {
	
	// (+, /, %, *, -, ++, --)
	// arithmatic oprators

	public static void main(String[] args) {
		int x = 10;
		int y = 20;
		
		//          1. addition
		// +
		// x + y = 10 + 20 = 30
		
		
		System.out.println("addition : " + ( x + y));
		System.out.println("addition : " + (y + x));
		System.out.println(x + y);
		System.out.println(y + x);
		
		System.out.println("-------------------------------------------------------------------");
		
		
		
		// 2. Subtraction  
		
		int a = 8;
		int b = 5;
		
		//  a - b = 8 - 5 = 3
		// b - a = 5 - 8 = -3
		
		System.out.println("substraction : " + (a - b));
		System.out.println("substraction : " + ( b - a));
		System.out.println(a - b);
		System.out.println(b - a);
		
		System.out.println("-------------------------------------------------------------------");
		

		
		// 3. multiplication
		
		int j = 100;
		int k = 200;
		
		// j * k = 100 * 200 = 20000
		
		System.out.println("multiplication : " + (j * k));
		System.out.println(j * k);
		
		System.out.println("-------------------------------------------------------------------");
		
		// 4. division
		
		float m = 846;
	    float n = 32;
	    
	    // Division = m / n = 846/32 =
	    // Division = n / m = 32 /846 =
	    
	    System.out.println("division : " + (m / n));
	    System.out.println(m / n);
	    System.out.println("division : " +  (n/m));
	    System.out.println(n/m);
	    
	    System.out.println("-------------------------------------------------------------------");
	    
	    
	   // 5. modulus
	  
	    float o = 300;
	    float p = 100;
	    
	    // modulus =  0 % p = 300 % 100 =
	    
	    System.out.println("modulus : " +(o % p));
	    System.out.println(p % o);
	    
	    System.out.println("-------------------------------------------------------------------");

	    
	    System.out.println("-------------------------------------------------------------------");
	    
	    int q = 2;
	    q ++; // q = q + 1
	    System.out.println(q);
	
	    
	    int w = 5;
	    w--; // w = w - 1
	    System.out.println(w);
	
	}

}
