package OnlineJava;

import java.util.Scanner;

public class ReverseString {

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
	}
}
