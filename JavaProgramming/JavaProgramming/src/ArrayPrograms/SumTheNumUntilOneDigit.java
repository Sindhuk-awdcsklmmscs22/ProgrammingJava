package ArrayPrograms;

public class SumTheNumUntilOneDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 357573;
		String s = String.valueOf(n);
		int sum = 0 ;
		while (s.length()!=1) {
			sum=0;
			for (int i = 0; i < s.length(); i++) {
				if (i<2) {
					sum+=s.charAt(i)-'0';
				}
			}
			s = String.valueOf(sum)+s.substring(2);
			System.out.println(s);
		}
	}
}
