package StringProgramsWithSentence;

public class SwapFirstAndLastWord {

	public static void main(String[] args) {
		
		String str = "hello welcome to java programming";
		String words[] = str.split(" ");
		for (int i = 0; i < words.length; i++) {
			String temp = words[words.length-1];
			words[words.length-1] = words[0];
			words[0] = temp;
		}
		for (int i = 0; i < words.length; i++) {
			System.out.print(words[i]+" ");
		}
	}
}
