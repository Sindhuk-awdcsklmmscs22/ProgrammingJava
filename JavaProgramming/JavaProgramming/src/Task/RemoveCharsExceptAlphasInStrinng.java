package Task;

import java.util.Arrays;

public class RemoveCharsExceptAlphasInStrinng {

	public static void main(String[] args) {

		String[] s = { "Java@12", "sql", "Malayalam@", "apple" };
		String[] s1 = new String[s.length];
		boolean notAlpha = false;
		for (int i = 0; i < s.length; i++) {
			String temp = "";
			for (int j = 0; j < s[i].length(); j++) {
				char ch = s[i].charAt(j);
				if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') {
					temp += ch;
				} 
//					else {
//					notAlpha = true;
//					break;
//				}
//				if (notAlpha == false)
//					continue;
			}
			s1[i] = temp;
		}
		System.out.println(Arrays.toString(s1));
	}
}
