package StringProgramsWithSentence;

import java.util.HashSet;
import java.util.Set;

public class Panagram {

	public static void main(String[] args) {
		// The quick brown fox jumps over the lazy dog
		//Pack my box with five dozen liquor jugs
		//Waltz, bad nymph, for quick jigs vex
		//Sphinx of black quartz, judge my vow
		
		String s = "The quick brown fox jumps over the lazy dog";
		s=s.toLowerCase();
		HashSet<Character> set = new HashSet<Character>();
		for(char c : s.toCharArray()) {
			if(Character.isLetter(c)) {
				set.add(c);
			}
		}
		if (set.size()==26) {
			System.out.println("Panagram");
		} else {
			System.out.println("Not Panagram");
		}
//		for (int i = 0; i < s.length(); i++) {
//			if (s.charAt(i)>='a' && s.charAt(i)<='z' || s.charAt(i)>='A' && s.charAt(i)<='Z') {
//				set.add(s.charAt(i));
//			}
//		}
//		System.out.println(set.size());
//		if (set.size()==26) {
//			System.out.println("Panagram");
//		} else {
//			System.out.println("Not Panagram");
//		}
	}
}
