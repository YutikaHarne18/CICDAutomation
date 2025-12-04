package CoreJavaQuestions;

public class FloydsTriangle {
	public static void main(String[] args) {
		
//		“Floyd’s Triangle is a pattern of numbers starting from 1 and arranged in rows. 
//		Each next row has one more number than the previous row. I use a counter variable that keeps increasing,
//		and two nested loops: the outer loop for rows and the inner loop for printing numbers.”
		
		int rows = 5 ;
		int number = 1 ;
		
		for(int i = 1 ; i<= rows ; i++)
		{
			for(int a = 1 ; a <= i ; a++)
			{
				System.out.println(number + " ");
				number++;
			}
			System.out.println();
		}
		
		
	}	
}
