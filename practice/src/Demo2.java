public class Demo2 {

	public static void main(String[] args) {
		System.out.println("hello sam");
		print();
		
		System.out.println(add());

	}
	
	static void print() {
		System.out.println("hey this is print method");
	}
	 
	static int add () {
		int a = 100;
		int b = 200;
		int result = a + b ;
		return result;
	}

}
