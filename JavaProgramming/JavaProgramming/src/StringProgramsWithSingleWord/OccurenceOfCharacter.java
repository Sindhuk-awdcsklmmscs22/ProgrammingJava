package StringProgramsWithSingleWord;

import java.util.LinkedHashMap;

public class OccurenceOfCharacter {

	public static void main(String[] args) {

		String str = "aabbabacddddd";
		int max = 0;
		Character maxOccurenceChar = null;
		LinkedHashMap<Character, Integer> hash = new LinkedHashMap<Character, Integer>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (hash.containsKey(ch)) {
				hash.put(ch, hash.get(ch)+1);
			}
			else {
				hash.put(ch, 1);
			}
		}
		for(Character s : hash.keySet()) {
			if (hash.get(s)>max) {
				max=hash.get(s);
				maxOccurenceChar = s;
			}
		}
		System.out.println(hash);
		System.out.println("Max Occurence character : "+maxOccurenceChar);
	}

}
