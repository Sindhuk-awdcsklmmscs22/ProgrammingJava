package Programs;

public class CharacterOccurence {

	public static void main(String[] args) {

		String s = "remoremo";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			int count = 0;
			int k;
			for (k = 0; k < i; k++) {
				if (s.charAt(k)==ch) {
					break;
				}
			}
			if (k != i) {
                continue;
            }

			for (int j = 0; j < s.length(); j++) {
				if (s.charAt(j)==ch) {
					count++;
				}
			}
			System.out.println(ch+" count :"+count);
		}
	}

}
