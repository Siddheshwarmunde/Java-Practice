package pack1;

public class ThisEX {

	public static void main(String[] args) {
		
	Myclass c1 = new Myclass(33);
	c1.display();
	}
	}

class Myclass{
	// instance variable
	int age;
	
	// parameter
	Myclass(int age){
		this.age = age;
	}
	
	void display() {
		System.out.println("my age is : " + age);
	}
}
