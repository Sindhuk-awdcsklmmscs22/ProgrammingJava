package OnlineJava;

import java.util.Scanner;

public class StringUpperToLower {

	public static String toLower(String str) {
		String result = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch>='A' && ch<='Z') {
				ch=(char) (ch+32);
			}
			result+=ch; 
		}
		return result;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string : ");
		String str = sc.nextLine();
		String result = toLower(str);
		System.out.println(result);
	}

}
