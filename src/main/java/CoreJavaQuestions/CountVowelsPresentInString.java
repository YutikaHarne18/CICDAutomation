package CoreJavaQuestions;

public class CountVowelsPresentInString {
	
	public static void main(String[] args) {
		
//		“To count vowels in a string, I loop through each character 
//		and check if it is one of the vowels: a, e, i, o, u — either lowercase or uppercase. 
//		If it matches, I increase a counter. Finally, the counter gives the total number of vowels in the string.”
		
		String str = "Hello World";
		
		int count = 0;
		
		for(char c : str.toLowerCase().toCharArray())
		{
			if(c == 'a' || c =='e' || c =='i' || c == 'o'|| c == 'u')
			{
				count++;
			}
		}
		
		System.out.println("Vowel count = " + count);
	}

}
