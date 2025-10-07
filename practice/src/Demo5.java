
public class Demo5 {

	public static void main(String[] args) {
		System.out.println(add(15,10));
		System.out.println(sub(25,10));
		System.out.println(div(17,52));
		System.out.println(mult(10,9));
	}

	static int add(int a, int b) {
		int result = a + b;
		return result;
	}
	
	static int sub(int a, int b) {
	int result = a - b;
	return result;
	}
	
	static float div (float a, float b) {
		float result = a / b;
		return result;
	}
	
	static int mult (int a, int b) {
		int result = a * b;
		return result;
	}
}
