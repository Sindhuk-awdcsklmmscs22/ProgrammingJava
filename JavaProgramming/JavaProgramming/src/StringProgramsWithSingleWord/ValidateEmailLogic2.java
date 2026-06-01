package StringProgramsWithSingleWord;

public class ValidateEmailLogic2 {

	public static void main(String[] args) {
		String email = "sindhu12.@gmail.com";
		if (email.contains("@")) {
			String[] array = email.split("@");
			for (int i = 0; i < array.length - 1; i++) {
				if (array.length == 2 && !array[0].startsWith(".") && !array[0].endsWith(".")
						&& !array[0].contains("..") && array[0].matches("^[A-Z0-9a-z]+$")
						&& array[1].equals("gmail.com")) {
					System.out.println("valid");
				} else {
					System.out.println("Invalid");
				}
			}
		} else {
			System.out.println("Invalid");
		}
	}
}
