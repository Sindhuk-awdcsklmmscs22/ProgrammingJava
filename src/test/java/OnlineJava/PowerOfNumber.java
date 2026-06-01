package OnlineJava;

import java.util.Scanner;

public class PowerOfNumber {

	public static int powerNum(int base, int pow) {
		int prod=1;
		for (int i = 1; i <= pow; i++) {
			prod*=base;
		}
		return prod;	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a base number : ");
		int base = sc.nextInt();
		System.out.println("Enter a power number : ");
		int pow = sc.nextInt();
		int result = powerNum(base, pow);
		System.out.println(result);
	}

}
