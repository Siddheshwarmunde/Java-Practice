package pack1;

public class ThisExample {
	String name = "sam";
	int age = 25;
	

	public static void main(String[] args) {
		int age = 10;
		String name = "sidd";
		
		ThisExample obj = new ThisExample();
		
		System.out.println(obj.age);
		System.out.println(obj.name);
		System.out.println("=====================");
		System.out.println(age);
		System.out.println(name);
		

	}

}
