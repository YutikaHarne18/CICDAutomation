package CoreJavaQuestions;

public class FibonacciSeries {

	public static void main(String[] args) {
//		“Fibonacci series means each number is the sum of the previous two numbers. It starts with 0 and 1. 
//		I use two variables, a and b, then print them and keep generating the next number using next = a + b. 
//		After printing, I shift values: a becomes b, and b becomes next.”

        int n = 10; // print first 10 numbers

        int a = 0, b = 1;

        System.out.print(a + " " + b);

        for (int i = 2; i < n; i++) {
            int next = a + b;
            System.out.print(" " + next);

            a = b;
            b = next;
        }
		
	}
	
}
