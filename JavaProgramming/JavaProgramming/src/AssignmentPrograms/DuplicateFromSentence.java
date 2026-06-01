package AssignmentPrograms;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class DuplicateFromSentence {

	public static void main(String[] args) {
		
		String str = "my name is my name is Sindhu";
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
		for(Entry<String, Integer> map : hash.entrySet()) {
			if (map.getValue()>1) {
				System.out.println(map.getKey());
			}
		}
	}

}
