package OnlineJava;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string : ");
		String str = sc.nextLine();
		String res ="";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			res=ch+res;
		}
		System.out.println(res);
		if (str.equals(res)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
	}
}
