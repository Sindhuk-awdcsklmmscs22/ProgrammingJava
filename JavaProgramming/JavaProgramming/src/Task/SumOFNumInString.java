package Task;

public class SumOFNumInString {

	public static void main(String[] args) {
		
		String str = "a1b34c5";
		int sum =0;
		for(int i=0; i<str.length(); i++) {
			if (str.charAt(i)>='0' && str.charAt(i)<='9') {
				sum += str.charAt(i)-'0';
			}
		}
		System.out.println(sum);
	}

}
