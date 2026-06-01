package OnlineJava;

import java.util.Scanner;

public class CharType {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string : ");
		String str = sc.nextLine();
		
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if (ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'||ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				System.out.println(ch+"------------> vowel");
			} else if (ch>='A' && ch<='Z' || ch>='a' && ch<='z') {
				System.out.println(ch+"------------> consonant");
			}else if (ch>='0'&& ch<='9') {
				System.out.println(ch+"------------> number");
			}else {
				System.out.println(ch+"------------> special character");
			}
		}
	}

}
