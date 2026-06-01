package OnlineJava;

import java.util.Scanner;

public class AnagramString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first string : ");
		String str = sc.nextLine();
		
		System.out.println("Enter second string : ");
		String str1 = sc.nextLine();
		
		if (str.length()!=str1.length()) {
			System.out.println("Not a Anagram String");
			return;
		}
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			int c1=0;
			int c2=0;
			for (int j = 0; j < str1.length(); j++) {
				char ch1 = str1.charAt(j);
				if (ch==ch1) {
					c1++;
				}
			}
			for (int k = 0; k < str.length(); k++) {
				char ch2 = str.charAt(k);
				if (ch==ch2) {
					c2++;
				}
			}
			if (c1!=c2) {
				System.out.println("Not An Anagram");
				return;
			}
		}
		System.out.println("Anagram string");
	}

}
