package CoreJavaQuestions;

public class CountWordsInString {

	public static void main(String[] args) {
		
//		“To count words in a string, I trim the string to remove extra spaces, 
//		then split it based on one or more spaces using split("\\s+"). 
//		The length of the resulting array gives the total number of words. 
//		This is the simplest and most reliable method.”
		
//		trim() -> removes spaces at the beginning and end
//		split("\\s+") -> splits whenever one or more spaces occur
//		words.length -> gives total words
		
		String str = " Hello World welcome   ";
		
		str = str.trim(); //remove leading and trailing spaces
		
		System.out.println(str);
		
		String[] words = str.split("\\s+"); //split on one or more spaces
		
		System.out.println("Word Count = " + words.length);
		
	}
	
}
