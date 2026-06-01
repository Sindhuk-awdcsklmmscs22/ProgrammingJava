package OnlineJava;

import java.util.Scanner;

public class PanagramNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		long n = sc.nextLong();
		int c0 =0,c1=0,c2=0,c3=0,c4=0,c5=0,c6=0,c7=0,c8=0,c9=0;
		while (n!=0) {
			long digit = n%10;
			if (digit==0)c0++;
			else if (digit==1) c1++;
			else if (digit==2) c2++;
			else if (digit==3) c3++;
			else if (digit==4) c4++;
			else if (digit==5) c5++;
			else if (digit==6) c6++;
			else if (digit==7) c7++;
			else if (digit==8) c8++;
			else if (digit==9) c9++;
			n/=10;
		}
		if (c0>1 && c1>1 && c2>1 && c3>1 && c4>1 && c5>1 && c6>1 && c7>1 && c8>1 && c9>1) {
			System.out.println("Panagram");
		}else {
			System.out.println("Not Panagram");
		}
	}

}
