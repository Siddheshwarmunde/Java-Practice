package pack1;

public class Assignment_operators {

	public static void main(String[] args) {
		// Assignment	(=, +=, -=, *=, /=, %=)
		int x = 10;
		
		// 1. simple assignment
		System.out.println("values of x : " + x);  // 10
		
		// 2. add on
		x += 5;
		// x = x + 5
		// x = 10 + 5 
		// x = 15
		System.out.println(x);
		System.out.println(" value of x after x += 5 : " + x);  // 15
		System.out.println(x);
		
		// 3. substract and assign
		x -= 5;
		// x = x - 5
		// x = 10 - 5
		// x = 7
		System.out.println(x);
		System.out.println("value of x after x -= 5 :" + x);
		System.out.println(x);
		
		// 4. multiply assignment
		x *= 5;
		// x = x * 5
		// x = 5 * 5 
		// x = 25
		System.out.println(x);
		System.out.println(" value of x after x *= : " + x);
		System.out.println(x);
		
		// 5. division
		
		x /= 5;
		// x = x /  5 = 50/5 = 10
		System.out.println(x);
		System.out.println("value of x after x/= 5 : " + x);
		
	}

}
