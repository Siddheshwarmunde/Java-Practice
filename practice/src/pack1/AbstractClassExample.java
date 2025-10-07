package pack1;

public class AbstractClassExample {

	public static void main(String[] args) {
	
		 
		//	Pareants p1 = new Pareants();
		/*
		child1 c1 = new child1();
		child2 c2 = new child2();
		child3 c3 = new child3();
		child4 c4 = new child4();
	    child5 c5 = new child5();
		
	    
	    c1.display();
		c2.display();
		c3.display();
		c4.display();
		c5.display(); 
		
		Nothing n1 = new Nothing();
		n1.run();
		n1.start();  
		
		manager m1 = new manager();
		developer d1 = new developer();
		tester t1 = new tester();
		
		System.out.println("salary of manager is : " + m1.getsalary());
		System.out.println("salaey o develper is : " + d1.getsalary());
		System.out.println("salary of tester is : " + t1.getsalary());
		
		
		
		*/
		
		kid k1 = new kid();
		k1.teach();
		k1.work();
	}

}
// ✅ 1. Basic Abstract Class Example
/* abstract class Pareants{
	
	abstract void display();
	
}

class child1{
	void display() {
		System.out.println("this is first child");
	}
}

class child2{
	void display() {
		System.out.println("this is second child");
	}
}


class child3{
	void display() {
		System.out.println("this is third child");
	}
}


class child4{
	void display() {
		System.out.println("this is fourtht child");
	}
}



class child5{
	void display() {
		System.out.println("this is fifth child");
	}
}


// ✅ 2. Abstract Class with Constructor

abstract class Shape{
	Shape(){
		System.out.println("this is constructor called");
	}
	
	abstract void start();
	
	void run() {
		System.out.println("this is normal method from abstract calss");
	}
}

class Nothing extends Shape{
	void start() {
		System.out.println("this is abstract method clling fom child class");
	}
}
 
// ✅ 4. Abstract Class with Multiple Subclasses


abstract class Emp{
	abstract int getsalary();
}

class manager extends Emp{
	int getsalary() {
		return  50000;
	}
	
}

class developer extends Emp{
	int getsalary () {
		return 30000;
	}
	
}

class tester extends Emp{
	int getsalary () {
		return 20000;
	}
}

*/

abstract class Teacher{
	abstract void teach();
}

abstract class student extends Teacher{

	abstract void work();
	
}

class kid extends student{
  void teach() {
	  System.out.println("kids are learning and method teach workinf");
  }
  
  void work() {
	  System.out.println("working method work");
  }
}