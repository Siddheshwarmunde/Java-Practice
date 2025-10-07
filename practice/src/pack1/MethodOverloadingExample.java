package pack1;

public class MethodOverloadingExample {
	
	static void add(int a, int b) {
		System.out.println("sum of two int number is : " + (a + b));
	}
	
	static void add(int a, int b, int c) {
		System.out.println("sum of three int number is :" + (a + b + c));
	}
	
	static void add(int a, double b) {
		System.out.println("sum of two float number is : " + (a + b));
	}
	
	static void add( double a, int b) {
		System.out.println("sum of two float number is : " + (a + b));
	}


	public static void main(String[] args) {
		add(2,4);
		add(12,40,21);
		add(10, 20.2);
		add(21.31, 32);
		
	}

}
