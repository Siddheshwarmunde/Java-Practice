package pack1;

public class ConstructorEx {
	
//	// 🔹 1. Default Constructor Example
//	
//	String name;
//	
//     ConstructorEx () {
//		name = "sam";
//	}
//	
//     
//  static class Kid{
//    	 String nam;
//    	 
//    	 Kid(){
//    		 nam = "sidd";
//    	 }
//     }
//     
//     

	public static void main(String[] args) {
		
//		ConstructorEx s1 = new ConstructorEx();
//		System.out.println("name of student is : " + s1.name);
//		
//		Kid k1 = new Kid();
//		System.out.println("name of student is : " + k1.nam);
		
//		Employee e1 = new Employee(12, "siddheshwar");
//		
//		System.out.println(e1.i + e1.name);
//		System.out.println("new boss of company is : " + e1.name + "  " + "and his number is :" + e1.i);
	
	book b1 = new book();
	book b2 = new book("java book");
	book b3 = new book("python book" , 299);
	
	
	System.out.println(b1.Title+ " ---- " + b1.pages);
	System.out.println(b2.Title+ " ---- " + b2.pages);
	System.out.println(b3.Title+ " ---- " + b3.pages);
	}
	
	
	
////	static class Employee {
////		
////		int i;
////		String name;
////		
////	Employee(int id, String n){
////		i = id;
////		name = n;
////		
////	}
//		
//	}
//	
//	
	
	
// constructor overloading
	
	static class book{
		
		String Title;
		int pages;
		
		book(){
			Title = "not given";
			pages = 0;
			
		}
		
book(String t){
	
	Title = t;
	pages = 100;
			
		}
		

book(String t, int p){
	Title = t;
	pages = p;
	
}



		
		
		
	}
	}

