package pack1;

public class InterfaceExample {

	public static void main(String[] args) {
		Rectagle r1 = new Rectagle();
		Triangle t1 = new Triangle();
		r1.calculateArea(22, 32);
		t1.calculateArea(212,344);
		

	}

}  

interface area {
	void calculateArea(int length, int breadth);
}

class Rectagle implements area{

	@Override
	public void calculateArea(int length, int breadth) {
		System.out.println("area of rectangle is :" + (length * breadth));
		
	}
	
}

class Triangle implements area{

	@Override
	public void calculateArea(int length, int breadth ) {
		// TODO Auto-generated method stub
		System.out.println("area of triangle  is :" + (length * breadth / 2) );
	}
	
}