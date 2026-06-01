package StringProgramsWithSingleWord;

public class CountAlphabetsDigitsSpecialChars {

	public static void main(String[] args) {
		String str = "abc234!@#&";
		int alphaCount = 0;
		int numCount = 0;
		int spclCharCount = 0;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch>='a' && ch<='z' || ch>='A' && ch<='Z') {
				alphaCount++;
			} else if (ch<='9' && ch>='0') {
				numCount++;
			}else {
				spclCharCount++;
			}
		}
		System.out.println(alphaCount);
		System.out.println(numCount);
		System.out.println(spclCharCount);
	}

}
