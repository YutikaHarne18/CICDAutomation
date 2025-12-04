package CoreJavaQuestions;

import java.util.HashMap;

public class DuplicateInStringUsingHashMap {
	
	public static void main(String[] args) {
		
//		“In this approach, I use a HashMap to count how many times each character appears. 
//		I loop through the string, and for every character, I increase its count in the HashMap using getOrDefault. 
//		After counting, I loop through the map and print only those characters whose count is greater than one. 
//		Those are the duplicate characters.”
		
		 String str = "programming";
	        str = str.toLowerCase();

	        HashMap<Character, Integer> map = new HashMap<>();

	        // Count frequency
	        for (char ch : str.toCharArray()) {
	            if (ch == ' ') continue;
	            map.put(ch, map.getOrDefault(ch, 0) + 1);
	        }

	        // Print duplicates
	        for (char ch : map.keySet()) {
	            if (map.get(ch) > 1) {
	                System.out.println("Duplicate: " + ch);
	            }
	        }
	        
	}

}
