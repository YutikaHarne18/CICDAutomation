package CoreJavaQuestions;

import java.util.Arrays;
import java.util.Collections;

public class ReverseTheArray {
	public static void main(String[] args) {
		
//		Type 1 - using Two Pointer Java Code
//		To reverse an array, I use a two-pointer approach. I keep one pointer at the start and one at the end, 
//		and swap the elements while moving both pointers toward the center. 
//		This method takes O(n) time and uses constant space because we only traverse the array once and don’t create any extra array.”
		
		int[] arr = {1,2,3,4,5};
		
		int start = 0;
		int end = arr.length-1;
		
		while(start<end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start++;
			end--; 
			
		}
		System.out.println(Arrays.toString(arr));
		
	
//		Type 2 - Using Collections
//		(Only works for Integer[], not int[]. Rarely asked)
		
		Integer[] arr1 = {1,2,3,4,5};
		Collections.reverse(Arrays.asList(arr1));
		
		System.out.println(Arrays.asList(arr1));
		
		
	}

}
