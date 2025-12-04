package CoreJavaQuestions;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicateInArray {

	public static void main(String[] args) {
		
//		Type 1 - Using HashSet
//		“To find duplicates in an array, I use a HashSet because it gives O(n) time. 
//		I iterate through the array and try adding each value to the set. If add() returns false, 
//		it means the element already exists, so it's a duplicate. This is the simplest and most efficient way without sorting.”
		
		int[] arr = {1, 2, 3, 2, 4, 3};
		
		Set<Integer> set = new HashSet<>();
		
		for (int num : arr)
		{
			if(!set.add(num))
			{
				System.out.println("Duplicate: " + num);
			}
		}
		
		System.out.println("==========================");
		
		
	}
	
}
