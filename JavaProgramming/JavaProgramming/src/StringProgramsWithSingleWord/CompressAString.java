package StringProgramsWithSingleWord;

import java.util.LinkedHashMap;
import java.util.Map;

public class CompressAString {

	public static void main(String[] args) {

//		String str = "aabbabac";
//		int count = 1;
//		for (int i = 0; i < str.length() - 1; i++) {
//
//			if (str.charAt(i) == str.charAt(i + 1)) {
//				count++;
//			} else {
//				System.out.print(str.charAt(i) +""+ count);
//				count =1;
//			}
//		}
//		System.out.print(str.charAt(str.length()-1) +""+ count);
		
		 String s = "eeeeddfffgmmmm";

	        LinkedHashMap<Character, Integer> hash = new LinkedHashMap<>();
	        for (int i = 0; i < s.length(); i++) {
	            char ch = s.charAt(i);
	            hash.put(ch, hash.getOrDefault(ch, 0) + 1);
	        }
	        for (Map.Entry<Character, Integer> entry : hash.entrySet()) {
	             if (entry.getValue() != 0) {
	                 System.out.print(entry.getKey()+""+entry.getValue());
	             }
	        }
	}
}
