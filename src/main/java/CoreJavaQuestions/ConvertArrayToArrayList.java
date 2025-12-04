package CoreJavaQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConvertArrayToArrayList {
	
	public static void main(String[] args) {
//		Type 1 - Using List
		String[] arr = {"A","B","C"};
		List<String> list = Arrays.asList(arr);
		
//		Type 2 - Using ArrayList
		String[] arr1 = {"A","B","C"};
		ArrayList<String> list1 = new ArrayList<String>(Arrays.asList(arr1));
		
//		Type 3 - Using Loop
		String[] arr2 = {"A","B","C"};
		ArrayList<String> list2 = new ArrayList<>();
		
		for (String s : arr2)
		{
			list.add(s);
		}

	}

}



