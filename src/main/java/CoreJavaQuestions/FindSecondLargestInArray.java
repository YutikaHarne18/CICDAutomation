package CoreJavaQuestions;

public class FindSecondLargestInArray {
	
	public static void main(String[] args) {
		
//		“To find the second largest number, I keep track of two values: the largest and the second largest.
//		I go through the array once. Whenever I find a number bigger than the largest, I update both largest and second largest.
//		If the number is not the largest but still bigger than second largest, then I update second largest.
//		In the end, the second largest value is my answer.”
		
		int[] arr = {10, 20, 5, 30, 25};
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int num : arr)
		{
			if (num > largest)
			{
				secondLargest = largest;
				largest = num ;
			}
			else if (num > secondLargest && num !=largest )
			{
				secondLargest = num ;
			}
		}
		System.out.println(secondLargest);
		
	}

}
