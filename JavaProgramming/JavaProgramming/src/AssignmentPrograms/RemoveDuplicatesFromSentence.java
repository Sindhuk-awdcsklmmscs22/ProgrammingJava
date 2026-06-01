package AssignmentPrograms;

import java.util.LinkedHashSet;

public class RemoveDuplicatesFromSentence {

	public static void main(String[] args) {
		
		String str = "My name is My name is Sindhu";
		String[] words = str.split(" ");
		LinkedHashSet<String> set = new LinkedHashSet<String>();
		for (int i = 0; i < words.length; i++) {
			set.add(words[i]);
		}
		System.out.println(set);
	}

}
