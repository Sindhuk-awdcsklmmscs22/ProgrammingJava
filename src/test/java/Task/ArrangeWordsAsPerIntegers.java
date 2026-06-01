package Task;

import java.util.Arrays;

public class ArrangeWordsAsPerIntegers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "name2 sindhu4 my1 is3";
		String words[] = str.split(" ");
		String str2[] = new String[words.length];
		for (int i = 0; i < words.length; i++) {
			String word = words[i];
			int index;
			for (int j = 0; j < word.length(); j++) {
				char ch = word.charAt(j);
				if (ch >= '0' && ch <= '9') {
					index = ch - '0' - 1;
					word = word.substring(0, word.length()-1);
					str2[index] = word;
				}
			}
		}
		for (int i = 0; i < str2.length; i++) {
			System.out.print(str2[i]+" ");
		}

	}

}
