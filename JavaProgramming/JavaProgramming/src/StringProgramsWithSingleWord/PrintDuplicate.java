package StringProgramsWithSingleWord;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class PrintDuplicate {

	public static void main(String[] args) {
		
		String str = "aabbabac";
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
		//System.out.println(hash);
		for(Entry<Character, Integer> map: hash.entrySet()) {
			if (map.getValue()>1) {
				System.out.println(map.getKey());
			} 
		}
	}
}
