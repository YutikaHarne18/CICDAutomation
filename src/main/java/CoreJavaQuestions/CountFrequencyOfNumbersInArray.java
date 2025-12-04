package CoreJavaQuestions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CountFrequencyOfNumbersInArray {

	public static void main(String[] args) {
		
//		Type 1 - Using HashMap
//		“To count the frequency of numbers in an array, I use a HashMap because it gives O(n) time complexity. 
//		I iterate through the array, and for each number, I update its count using getOrDefault
		
		int[] arr1 = {1, 2, 2, 3, 3, 3};

		Map<Integer, Integer> freq = new HashMap<>();

		for (int num : arr1) {
		    freq.put(num, freq.getOrDefault(num, 0) + 1);
		}

		System.out.println(freq);
		
//		Type 2 - Using Loop Sort+ Count
		
//		To count the frequency without using a HashMap, I first sort the array. After sorting, identical numbers come together. 
//		Then I loop through the array and keep a counter. If the next number is the same,
//		I increase the count; if it changes, I print the number and its frequency and reset the counter.
//		Finally, I print the last number. This method works in O(n log n) because of sorting, but the counting loop itself is O(n).”
		
		int[] arr = {1, 2, 2, 3, 3, 3};
		Arrays.sort(arr);

		int count = 1;

		for (int i = 0; i < arr.length - 1; i++) {
		    if (arr[i] == arr[i + 1]) {
		        count++;
		    } else {
		        System.out.println(arr[i] + " => " + count);
		        count = 1;
		    }
		}

		System.out.println(arr[arr.length - 1] + " => " + count);
	}
	
	
}
