package OnlineJava;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 153;
		int m = num, sum = 0;
		while (m!=0) {
			int digit = m%10;
			sum = digit*digit*digit+sum;
			m/=10;
		}
		if (sum==num) {
			System.out.println(num+" is Armstrong number");
		} else {
			System.out.println(num+" is not Armstrong number");
		}
	}

}
