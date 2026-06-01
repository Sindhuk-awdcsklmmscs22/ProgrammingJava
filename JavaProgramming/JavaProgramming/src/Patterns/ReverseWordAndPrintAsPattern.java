package Patterns;

public class ReverseWordAndPrintAsPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "hello";
		String reverse = new StringBuilder(str).reverse().toString();
		for (int i = 1; i <= reverse.length(); i++) {
			System.out.println(reverse.substring(0, i));
		}
	}
}
