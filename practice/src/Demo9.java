
public class Demo9 {

	public static void main(String[] args) {
	
		int a = 100;
		int b = 200;
		int c = 300;
		int d = 400;
		
		if ( a > b && a > c && a > d ) {
			System.out.println("a is greter");
		}
		
		else if ( b > a && b > c && b > d) {
			System.out.println("b is greater");
		}
		
		else if (c > a && c > b && c > d) {
			System.out.println("c is greator");
		}
		
		
		
		else {
			System.out.println("d is greator");
		}

	}

}
