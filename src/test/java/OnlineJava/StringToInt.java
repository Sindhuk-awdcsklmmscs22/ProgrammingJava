package OnlineJava;

import java.util.Scanner;

public class StringToInt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string : ");
		String str = sc.nextLine();
		int num=0;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch>='0' && ch<='9') {
				//System.out.print(ch-'0');
				int n = ch-'0';
				num = num*10+n;
			}
		}
		System.out.println(num);
	}
}
