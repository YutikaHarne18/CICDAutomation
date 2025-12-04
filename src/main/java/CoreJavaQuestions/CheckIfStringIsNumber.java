package CoreJavaQuestions;

public class CheckIfStringIsNumber {

	public static void main(String[] args) {
		
//		“To check if a string is a number, I try to convert it using Integer.parseInt() inside a try-catch block.
//		If it converts successfully, it’s a number. If it throws an exception, then it’s not a number. 
//		This is the simplest and most reliable method.”
		
		String str = "12345";
		
		try
		{
			Integer.parseInt(str);
			System.out.println("String is Number");
		}
		catch(NumberFormatException e)
		{
			System.out.println("String is Not Number");
		}
		
		
		
	}
	
}
