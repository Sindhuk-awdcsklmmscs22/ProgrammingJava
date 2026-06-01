package Task;

public class oddIndexReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "my name is sindhu kintali";
		String[] s = str.split(" ");
		String reverse ="";
		for(int i=0 ; i<s.length ; i++) {
			if (i%2!=0) {
				String s1 = "";
				for(int j=0; j<=s[i].length()-1;j++) {
					char ch = s[i].charAt(j);
					s1 = ch+s1;
				}
				reverse = reverse+s1+" ";
			} else {
				reverse = reverse+s[i]+" ";
			}
		}
		System.out.println(reverse);
	}
}
