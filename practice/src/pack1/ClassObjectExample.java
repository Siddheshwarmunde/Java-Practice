package pack1;

public class ClassObjectExample {
	
	static int addNum(int x, int y) {
		int sum = x + y;
		return sum;
	}

	public static void main(String[] args) {
	
		Car c1 = new Car();
		Car c2 = new Car();
		Car c3 = new Car();
		Car c4 = new Car();
		Car c5 = new Car();
	
		
		
		c1.carname="landcruiser";
		c2.carname="bmw";
		c3.carname="audi";
		c4.carname="toyota";
		c5.carname="mahindra";
		
		c1.displaycarname();
		c2.displaycarname();
		c3.displaycarname();
		c4.displaycarname();
		c5.displaycarname();
		
		
		System.out.println("the returm of sum is : " + c1.sum(24, 43));

		System.out.println("the returm of sum is : " + c1.sum(243434, 45435353));
		
		int total = addNum(100,200);
		System.out.println("total value is :"+ total);
		


	}

}

class Car {
	String carname;
	
	void displaycarname(){
		System.out.println("my upcoming car is : " + carname);
	}
	
	int sum(int a, int b) {
		return a + b;
		
	}
	
	
}
