package collection;

import java.util.*;
import java.util.Queue;


public class QueueExample {

	public static void main(String[] args) {
		
	      // method:
		 //	add()   - insert the specified element in the queue
		//	offer() - insert the specified element in the queue
			
			
	   // element () - return the head of the queue ( throw exception if empty )
	  // peek()     - return the head of the queue ( return null if empty )
			
	  // remove() - return and remove the head of the queue ( throw exception if empty )
	 //  poll()   - return and remove the head of the queue ( return null if empty )
			
		
		// add in last 
		// delete from first ,  in queue data structure
		
		
		Queue <Integer> queue1 = new LinkedList<>();
	    queue1.add(1);
	    queue1.offer(2);
		queue1.add(3);
		queue1.offer(4);
		System.out.println("queue content is : " + queue1); // queue content is : [1, 2, 3, 4]
		
		// queue1.clear();
		// System.out.println(queue1);
		
		System.out.println("first element is : " + queue1.element()); // first element is : 1

		System.out.println("first element is : " + queue1.peek()); // first element is : 1

		System.out.println("remove head of the element  : " + queue1.remove()); // remove head of the element  : 1
		System.out.println("after removing updated element : " + queue1); // after removing updated element : [2, 3, 4]
		
		System.out.println("remove the head of the element : " + queue1.poll()); // remove the head of the element : 2
		System.out.println("after removing updated element : " + queue1);  // after removing updated element : [3, 4]
	
		System.out.println("queue content is : " + queue1);
   
	}

}
