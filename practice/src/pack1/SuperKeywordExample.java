package pack1;

public class SuperKeywordExample {

	public static void main(String[] args) {
	
		child c1 = new child();
     // c1.name = "sam";
		c1.print();
	}

}

class Parent {
	String name = "sam";
	void print() {
		System.out.println("print name parent : " + name);
	}
}

class child extends Parent {
	void print() {
		super.print();
		super.name = "sidd";
		System.out.println("print name child : " + name);
		
	}
}