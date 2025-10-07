package pack1;

public class Logical {

	public static void main(String[] args) {
		// Logical	(&, |, !, &&, ||)


		boolean a = true;
		boolean b = false;
		
		
		System.out.println("value of a  : " + a);
		System.out.println("value of b  : " + b);
		System.out.println("-----------------------------------------");
		
		System.out.println( "a & b : " + (a & b));
		System.out.println("a && b : " + (a && b));
		System.out.println("!a : " + ( !a ));
		System.out.println("a | b : " + (a | b));
		System.out.println("a || b : " + (a || b));
		
		// output
//		value of a  : true
//		value of b  : false
//		-----------------------------------------
//		a & b : false
//		a && b : false
//		!a : false
//		a | b : true
//		a || b : true
	}

}
