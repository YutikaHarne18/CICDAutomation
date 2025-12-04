package CoreJavaQuestions;

public class LargestNumberInArray {

	public static void main(String[] args) {
		
//		“To find the largest number in an array, I initialize a variable max with the first element. 
//		Then I loop through the array and compare each element with max. If the current element is greater, I update max. 
//		After the loop finishes, max holds the largest value.
		
		int[] arr = {10, 25, 3, 99, 45};
		
		int max = arr[0];
		
		for (int num : arr) {
			if (num > max)
			{
				max = num ;
			}
		}
		
		System.out.println("Largest Number: " + max);
	}
	
}