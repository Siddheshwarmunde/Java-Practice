package pack1;

public class RecursionExample {
	
	static int factorial(int num) {
		if(num == 1)
			return 1;
		return num * factorial(num - 1);
	}

	public static void main(String[] args) {
		int answer = factorial(10);
		System.out.println(answer);
	}

}
