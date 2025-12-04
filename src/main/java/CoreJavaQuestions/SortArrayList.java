package CoreJavaQuestions;

import java.util.ArrayList;
import java.util.Collections;

public class SortArrayList {

	public static void main(String[] args) {
		
//		Type 1 - Using Collections.sort(null); Ascending Order
//		This will arrange the list in Ascending Order
//		To sort an ArrayList, I use Collections.sort() which arranges the elements in ascending order. 
//		This method is easy to use and internally uses an efficient sorting algorithm with O(n log n) time complexity.
//		If I want descending order, I use Collections.sort(list, Collections.reverseOrder()).”
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(3);
		list.add(1);
		list.add(99);
		list.add(5);
		list.add(8);
		list.add(9);
		
		Collections.sort(list);
		
		System.out.println(list);
		
		
//		Type 2 - Same in Descending Order
		
		Collections.sort(list, Collections.reverseOrder());
		
		System.out.println(list);
		
	}
	
}
