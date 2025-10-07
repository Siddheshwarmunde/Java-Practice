package pack1;

public class ConstructorExample {


	public static void main(String[] args) {
		
		Animal a1 = new Animal("ghoda");
		Animal a2 = new Animal("bail");
		
		
	//	a1.name = "dog";
		
		a1.displayNmae();
		a2.displayNmae();
		
	}

}

class Animal{
	String name;
	
	
	Animal(String text){
	 name = text;
		
	}
	
	void displayNmae() {
		System.out.println("name of animal is : " + name);
	}
}