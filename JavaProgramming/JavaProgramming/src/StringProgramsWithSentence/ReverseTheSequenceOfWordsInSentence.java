package StringProgramsWithSentence;

public class ReverseTheSequenceOfWordsInSentence {

	public static void main(String[] args) {
		
		String str = "I am a student";
		String[] words = str.split(" ");
		//without using 3rd variable
		for (int i = words.length-1; i >= 0; i--) {
			System.out.print(words[i]+" ");
		}
//		String res = "";
//		for (int i = 0; i < words.length; i++) {
//			res=words[i]+" "+res;
//		}
//		System.out.println(res);
	}
}
