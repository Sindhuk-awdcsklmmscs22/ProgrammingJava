package StringProgramsWithSingleWord;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class Anagram {

	public static void main(String[] args) {
		String s = "Racse";
		String s1 = "Cares";
		
		s = s.toLowerCase();
		s1 = s1.toLowerCase();
		
		LinkedHashMap<Character, Integer> hash = new LinkedHashMap<Character, Integer>();
		
		for(int i=0; i<s.length();i++) {
			char ch = s.charAt(i);
			hash.put(ch, hash.getOrDefault(ch, 0)+1);
		}
		
		for(int i=0; i<s1.length();i++) {
			char ch = s1.charAt(i);
			if (hash.containsKey(ch)) {
				hash.put(ch, hash.get(ch)-1);
			}else {
                System.out.println("Not Anagram");
            }
		}
		 for (Map.Entry<Character, Integer> entry : hash.entrySet()) {
	            if (entry.getValue() != 0) {
	                System.out.println("not anagram");
	            }
	        }
		 System.out.println("anagram");

//		if (s.length()==s1.length()) {
//			s=s.toLowerCase();
//			s1=s.toLowerCase();
//			char[] ch = s.toCharArray();
//			char[] ch1 = s1.toCharArray();
//			Arrays.sort(ch);
//			Arrays.sort(ch1);
//			if (Arrays.equals(ch, ch1)) {
//				System.out.println("Anagram");
//			} else {
//				System.out.println("Not an Anagram");
//			}
//		}
//		else {
//			System.out.println("Not an Anagram");
//		}
	}

}
