package StringProgramsWithSingleWord;

public class AllPossibleSubstringPalindrome {

	public static void main(String[] args) {

		String str = "aabbabac";
		int length = 0;
		String s1 = "";
		for (int i = 0; i < str.length(); i++) {
			for (int j = i + 1; j < str.length(); j++) {
				String s = str.substring(i, j);
//				String rev = new StringBuilder(s).reverse().toString();
				String rev = "";
				for (int k = 0; k < s.length(); k++) {
					rev = s.charAt(k)+rev;
				}
				if (s.equals(rev) && s.length()>1) {
					length = s.length();
					s1 = s;
					System.out.println(s1);
				}
			}
		}
		System.out.println(s1);
	}
}
