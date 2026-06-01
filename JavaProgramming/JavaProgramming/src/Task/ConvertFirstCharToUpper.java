package Task;

public class ConvertFirstCharToUpper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "race and care are anagram";
		String[] words = input.split(" ");
		for(int i=0; i<words.length; i++) {
			String word = words[i];
			word = Character.toUpperCase(word.charAt(0))+word.substring(1);
			System.out.print(word+" ");
		}
	}

}
