package NumberPrograms;

public class PrimeNumberLogic2 {

	public static void main(String[] args) {

		int n = 1;
		boolean flag = true;
		if (n < 2) {
			flag = false;
		} else {
			for (int i = 2; i < n; i++) {
				if (n % i == 0) {
					flag = false;
					break;
				}
			}
		}
		if (flag == true) {
			System.out.println(n + " is prime");
		} else {
			System.out.println(n + " is not prime");
		}
	}
}
