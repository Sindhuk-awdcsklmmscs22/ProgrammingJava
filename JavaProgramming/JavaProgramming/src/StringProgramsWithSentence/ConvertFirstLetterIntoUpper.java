package StringProgramsWithSentence;

public class ConvertFirstLetterIntoUpper {

	public static void main(String[] args) {
		
		String str = "my name is sindhu";
		String words[] = str.split(" ");
		for (int i = 0; i < words.length; i++) {
			String s =words[i];
			s = Character.toUpperCase(s.charAt(0))+s.substring(1);
			System.out.print(s+" ");
		}
	}
}
