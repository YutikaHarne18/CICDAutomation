package CoreJavaQuestions;

import java.util.HashMap;

public class DuplicateWordsInString {
	public static void main(String[] args) {
		
//		“To find duplicate words, I split the string into individual words and use a HashMap to count the frequency of each word. 
//		Then I check which words have a count greater than one and print them. Any word with frequency more than one is a duplicate.”
		
//		Convert the string to lowercase (to treat "Java" and "java" same).
//		Split the string by spaces → this creates a word array.
//		Use a HashMap:
//			key = word
//			value = count
//		Loop through each word and increase its count.
//		Print words whose count > 1.
		
		 String str = "Java is easy and Java is powerful";
	        str = str.toLowerCase();

	        String[] words = str.split(" ");

	        HashMap<String, Integer> map = new HashMap<>();

	        // Count frequency of each word
	        for (String word : words) {
	            map.put(word, map.getOrDefault(word, 0) + 1);
	        }

	        // Print duplicate words
	        for (String word : map.keySet()) {
	            if (map.get(word) > 1) {
	                System.out.println("Duplicate Word: " + word);
	            }
	        }
		
	}

}
