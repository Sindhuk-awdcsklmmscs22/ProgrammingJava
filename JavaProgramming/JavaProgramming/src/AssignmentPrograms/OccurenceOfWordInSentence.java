package AssignmentPrograms;

import java.util.LinkedHashMap;

public class OccurenceOfWordInSentence {

	public static void main(String[] args) {
		
		String str = "My name is my name is Sindhu";
		String[] str1 = str.split(" ");
		LinkedHashMap<String, Integer> hash = new LinkedHashMap<String, Integer>();
		for (int i = 0; i < str1.length; i++) {
			if (hash.containsKey(str1[i])) {
				hash.put(str1[i], hash.get(str1[i])+1);
			} else {
				hash.put(str1[i], 1);
			}
		}
		System.out.println(hash);
	}

}
