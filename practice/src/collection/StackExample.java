package collection;

import java.util.Stack;

public class StackExample {

	public static void main(String[] args) {
		// stack 
		// added to top of stack
		// remove from stop of the stack      // last in first out
		
		// elements are stored and accessed in last in first out manner
		
		// stack method :
		// push() - add an element on the top of the stack
		// pop()  - remove the element from the top of the stack
		
		// peek()  - return an object from the top of stack
		// search () - return the position of the element from the top of the stack
		// empty() - check whether the stack is empty or not
		
		Stack <Integer> stack1 = new Stack<>();
		
	   // push() method : 
		stack1.push(1);
		stack1.push(2);
		stack1.push(3);
		stack1.push(4);
		stack1.push(5);
		
		System.out.println("stack content is : " + stack1); // stack content is : [1, 2, 3, 4, 5]
		
		// pop() method : 
		stack1.pop();
		System.out.println("stack content after removing element from top: " + stack1); // stack content after removing element from top: [1, 2, 3, 4]
		
		System.out.println(stack1);
		stack1.pop();
		System.out.println("stack content after removing element from top: " + stack1); // stack content after removing element from top: [1, 2, 3, 4]
		
	
		System.out.println("element from the top of the stack is : " + stack1.peek());
		
		stack1.search(3);
		System.out.println(stack1.search(3));
		
		stack1.equals(3);
		System.out.println(stack1.equals(3));
	}

}
