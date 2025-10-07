package pack1;

public class PolymorphisamExample {

	public static void main(String[] args) {
		
		String v  = "java";
		String k = "programming";
		String str  = v + k;
		System.out.println(str);
	
//b b1 = new b();
//b1.name = "sam";
//b1.display();
		
		int sum = add(12,32);
		System.out.println(sum);
		
		int sum1 = add(10,20,30);
		System.out.println(sum1);
		
	}
	
	static int add(int a , int b) {
		return (a + b);
	}
	
	static int add(int a, int b, int c) {
		return (a + b + c);
	}
	
	
	}



// method overriding
//
//class a {
//	String name;
//	
//	void display() {
//		System.out.println("the a is " + name);
//	}
//}
//
//class b extends a {
//	void display() {
//		System.out.println("the b is " + name);
//	}
//}
