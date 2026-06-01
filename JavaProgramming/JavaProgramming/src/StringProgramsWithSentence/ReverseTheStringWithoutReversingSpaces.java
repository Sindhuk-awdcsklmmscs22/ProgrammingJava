package StringProgramsWithSentence;

public class ReverseTheStringWithoutReversingSpaces {

	public static void main(String[] args) {
		
		String str = "I love India";
		String s = str.replace(" ", "");
		int index = s.length()-1;
		for (int i = 0; i<str.length(); i++) {
			if (str.charAt(i)==' ') {
				System.out.print(" ");
			} else {
				System.out.print(s.charAt(index--));
			}
		}
	}
}
