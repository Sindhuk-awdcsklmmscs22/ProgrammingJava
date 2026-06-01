package OnlineJava;

import java.util.Scanner;

public class StrongNumber {
	
	public static int factorial(int num) {
		
		int prod = 1;
		for (int i = num; i > 1; i--) {
			prod*=i;
		}
		return prod;
	}
	
	public static int sumOfDigit(int num) {
		
		int sum = 0;
		while (num!=0) {
			int digit = num%10;
			sum+=factorial(digit);
			num/=10;
		}
		return sum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		int sum =sumOfDigit(n);
		if (sum==n) {
			System.out.println("Strong Number");
		} else {
			System.out.println("Not a Strong Number");
		}
	}

}
