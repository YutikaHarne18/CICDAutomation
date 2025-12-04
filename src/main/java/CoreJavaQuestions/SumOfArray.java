package CoreJavaQuestions;

public class SumOfArray {
	
	public static void main(String[] args) {
		
//		“To find the sum of an array, I initialize a variable sum with 0 and loop through the array.
//		In each iteration, I add the current number to sum. After the loop finishes, 
//		sum contains the total of all elements. This runs in O(n) time.”
		
		int[] arr = {5, 2, 8, 1, 3};
		
		int sum = 0;
		
		for(int num : arr)
		{
			sum += num ;
		}
		
		
		System.out.println("Total Sum of Array is : " + sum);
	}

}
