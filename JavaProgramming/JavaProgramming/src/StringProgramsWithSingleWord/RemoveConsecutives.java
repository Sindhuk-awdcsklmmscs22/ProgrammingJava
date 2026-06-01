package StringProgramsWithSingleWord;

public class RemoveConsecutives {
	public static void main(String[] args) {
		String str = "abccba";
		boolean changed = true;
		while (changed) {
			changed = false;
			StringBuilder result = new StringBuilder();
			int i = 0;
			while (i < str.length()) {
				char ch = str.charAt(i);
				int count = 1;
				while (i + 1 < str.length() && str.charAt(i + 1) == ch) {
					count++;
					i++;
				}
				if (count == 1) {
					result.append(ch);
				} else {
					changed = true;
				}
				i++;
			}
			str = result.toString();
			//System.out.println(str);
		}
		System.out.println("Final Result: " + str);
	}

}
