package OnlineJava;

import java.util.Scanner;

public class ReverseEvenIndexWords {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string : ");
		String str = sc.nextLine();

		String[] words = str.split(" ");
		String result = "";

		for (int i = 0; i < words.length; i++) {

			if (i % 2 == 0) {
				String rev = "";
				for (int j = words[i].length() - 1; j >= 0; j--) {
					rev = rev + words[i].charAt(j);
				}
				result = result + rev + " ";
			} else {
				result = result + words[i] + " ";
			}
		}
		System.out.println(result);
	}
}
