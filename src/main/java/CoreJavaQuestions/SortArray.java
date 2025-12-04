package CoreJavaQuestions;

import java.util.Arrays;
import java.util.Collections;

public class SortArray {

	public static void main(String[] args) {
		
//		Type 1 - Ascending Order
//		“To sort an array, the easiest way in Java is to use Arrays.sort(). It sorts the array in ascending order. 
//		Internally it uses efficient algorithms like QuickSort and MergeSort depending on the data type. 
//		This approach is simple, fast, and runs in O(n log n) time.”
		
		int[] arr = {1,2,4,6,9};
		
		Arrays.sort(arr);
		
		System.out.println(Arrays.toString(arr)); // Always use this Arrays.toString to print the output of Array
		
//		Type 2 - Descending Order
		
		Integer[] arr1 = {1,2,4,6,9};
		
		Arrays.sort(arr1, Collections.reverseOrder());
		System.out.println(Arrays.toString(arr1));
		
		
	}
	
}
