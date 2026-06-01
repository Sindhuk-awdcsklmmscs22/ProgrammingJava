package StringProgramsWithSingleWord;

public class PalindromeString {

	public static void main(String[] args) {
		
		String str = "Madam";
		String rev ="";
		for(int i=0 ; i<= str.length()-1; i++) {
			char ch = str.charAt(i);
			rev = ch+rev;
		}
		System.out.println(str);
		System.out.println(rev);
		if (str.equalsIgnoreCase(rev)) {
			System.out.println(str+" is palindrome");
		} else {
			System.out.println(str+" is not palindrome");
		}
	}
}
