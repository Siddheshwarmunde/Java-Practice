
public class Deemo13 {
	
	int a = 10;
	int b = 20;
	
	static int c = 50;
	static int d = 70;

	public static void main(String[] args) {
		System.out.println(c);  // 50   static
		Deemo13.c = 500;
		System.out.println(c);
		System.out.println(d);  // 70   static
		
		System.out.println("---------------------------------------------");
		
		Deemo13 d1 = new Deemo13();  // non static
		Deemo13 d2 = new Deemo13();
		
		d1.a = 100;
		System.out.println(d1.a); 
		System.out.println(d1.b);
		
		System.out.println("--------------------------");
		
		System.out.println(d2.a);
		System.out.println(d2.b);

	}

}
