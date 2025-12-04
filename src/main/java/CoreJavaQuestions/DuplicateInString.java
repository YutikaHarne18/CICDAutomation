package CoreJavaQuestions;

public class DuplicateInString {
	public static void main(String[] args) {
		
//		How It Works (Simple Explanation)

//		indexOf(ch) → first position of character
//		lastIndexOf(ch) → last position of same character(it will check from back side)
//		If both positions are different → it's duplicate
//		We print it only once
		
		
		
		String str = "programming ";
		str = str.toLowerCase();
		
		for(int i = 0 ; i < str.length() ;i++)
		{
			char ch = str.charAt(i);
			
//			Skip Space
			if (ch == ' ')
            continue;
			
//			check duplicate
			if (str.indexOf(ch) != str.lastIndexOf(ch))
			{
//				Print only once
				if(i == str.indexOf(ch))
				{
					System.out.println("Duplicate:  " + ch);
				}
			}
		}
		
	}

}
