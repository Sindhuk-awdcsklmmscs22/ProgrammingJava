package OnlineJava;

public class ReverseWordInSentence {

	public static void main(String[] args) {

		String str = "my name is sindhu";
		String[] words = str.split(" ");

		for (int i = words.length - 1; i >= 0; i--) {
			if (words[i].equals("name")) {
				for (int j = words[i].length() - 1; j >= 0; j--) {
					System.out.print(words[i].charAt(j));
				}
				System.out.print(" ");
			} else {
				System.out.print(words[i]+" ");
			}
		}
		System.out.println();
	}

}
