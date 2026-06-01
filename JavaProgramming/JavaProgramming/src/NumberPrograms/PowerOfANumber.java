package NumberPrograms;

public class PowerOfANumber {

	public static void main(String[] args) {
		
		int base = 2;
		int power = 3;
		int result = 1;
		for(int i = 1; i <= power ; i++) {
			result*=base;
		}
		System.out.println(base+" power "+power+" : "+result);
	}
}
