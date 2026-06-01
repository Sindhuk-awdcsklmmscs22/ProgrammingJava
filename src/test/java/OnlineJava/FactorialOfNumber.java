package OnlineJava;

import java.util.Scanner;

public class FactorialOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		int prod =1;
		for (int i = n; i >=1; i--) {
			prod*=i;
		}
		System.out.println("Factorial of : "+prod);
	}

}
