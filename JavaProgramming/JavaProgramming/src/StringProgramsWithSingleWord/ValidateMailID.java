package StringProgramsWithSingleWord;

public class ValidateMailID {

	public static void main(String[] args) {

		String mail = "gmail.com";

		boolean valid = true;
		int index = mail.indexOf('@');
		//System.out.println(index);
		if (index == -1) {
			valid = false;
		} else {
			String domain = mail.substring(index + 1);
			String username = mail.substring(0, index);
			if ((username.length() == 0) || !domain.equals("gmail.com") || username.contains("..")) {
				valid = false;
			}
			
			int dotIndex = mail.indexOf('.');
			if (dotIndex == '0' || dotIndex == domain.length() - 1) {
				valid = false;
			}
			for (char ch : mail.toCharArray()) {
				if (!(ch == '.' || ch == '@' || ch == '_' || (ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')
						|| (ch <= '9' && ch >= '0'))) {
					valid = false;
				}
			}
		}
		if (valid) {
			System.out.println(mail + " -------> VALID");
		} else {
			System.out.println(mail + " -------> INVALID");
		}

	}
}
