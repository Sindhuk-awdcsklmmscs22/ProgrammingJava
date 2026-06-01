package OnlineJava;

import java.util.Scanner;

public class SumOfDigitsInNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		int sum =0;
		int m=n;
		while (m!=0) {
			int digit = m%10;
			sum +=digit;
			m/=10;
		}
		System.out.println(sum);
	}

}
