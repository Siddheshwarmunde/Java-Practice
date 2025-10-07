package pack1;

public class Condition {

	public static void main(String[] args) {
		// Condition	(?:)

		int x = 101;
		int y = 543;
		int max = (x>y?x:y);
		System.out.println("max number is : " + max);
		
		System.out.println("print bigger value : " + (x > y ? x : y));
		System.out.println("true or false : " + (x > y ? "x is bigger" : "y is bigger"));
		
		// output 
//		print bigger value : 543
//		true or false : y is bigger
		
		// 2. check even or odd
		int num = 100;
		String evenodd = (num % 2 == 0 ) ? "even" : "odd";
				System.out.println("number is " + evenodd);
				
				
				// CHECK AGE ELIGIBLE FOR DL
		
			int age = 88;
			String agechecker = (age >= 18 ) ? "eligible for dl" : "not eligible for dl";
			System.out.println(agechecker);
			
			// check pass or fail
			
			int mark = 70;
			String passfail = (mark > 35) ? "pass" : "fail";
			System.out.println("pass or fail : " + passfail);
				
	
	}

}
