package StringProgramsWithSingleWord;

public class CountOfCharacterTypesUsingRegEx {

	public static void main(String[] args) {

		String str = "abdsC,NFKJ9#&^^%CSawkm1223";
		
		String lowerCount = str.replaceAll("[^A-Z]", "");
		System.out.println(lowerCount.length());
		String upperCount = str.replaceAll("[^a-z]", "");
		System.out.println(upperCount.length());
		String digitCount = str.replaceAll("[^0-9]", "");
		System.out.println(digitCount.length());
		String specialCharCount = str.replaceAll("[A-Z0-9a-z]", "");
		System.out.println(specialCharCount.length());

	}
}
