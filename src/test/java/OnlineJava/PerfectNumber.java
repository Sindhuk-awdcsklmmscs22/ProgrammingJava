package OnlineJava;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		int sum =0;
		for (int i = 1; i <= n/2; i++) {
			if (n%i==0) {
				sum+=i;
			}
		}
		if (n==sum) {
			System.out.println(n+" is Perfect Number");
		} else {
			System.out.println(n+" is not Perfect Number");
		}
	}

}
