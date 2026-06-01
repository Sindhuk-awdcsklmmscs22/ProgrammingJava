package StringProgramsWithSingleWord;

public class ExpandString {

	public static void main(String[] args) {
		
		String str = "a3b4c2d3";
		for (int i = 0; i < str.length(); i+=2) {
			char ch = str.charAt(i);
			int count = str.charAt(i+1)-48;
			for (int j = 1; j <= count; j++) {
				System.out.print(ch);
			}
		}
	}
}
