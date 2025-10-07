package pack1;

public class MethodOverridingExample {

	public static void main(String[] args) {
		Dog d1 = new Dog();
		d1.name = "rocky";
		d1.display();
		
//		Animal12 a1 = new Animal12();
//		a1.name="cat";
//		a1.display();
				

	}

}

class Animal12 {
	String name;
	void display() {
		System.out.println("name od animal is : " + name);
		
		
	
	}
}


class Dog extends Animal12{
	void display() {
		System.out.println("name of dog is :" + name);
	}

	
}