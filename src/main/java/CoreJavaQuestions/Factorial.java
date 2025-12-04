package CoreJavaQuestions;

public class Factorial {
	public static void main(String[] args) {
		
//		To find the factorial of a number, I multiply all numbers from 1 to that number.
//		For example, factorial of 5 is 5×4×3×2×1 = 120. In Java, I can do this using a loop: start with result = 1, 
//		then multiply result by each number up to n.”
		
		int n = 5;
		
		int fact = 1;
		
		for(int i = 1 ; i <= n ; i++) 
		{
			fact = fact * i ; // Use i Here REMEMBERRR
		}
		
		System.out.println(fact);
		
	}

}
