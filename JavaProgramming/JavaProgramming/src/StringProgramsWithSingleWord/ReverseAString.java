package StringProgramsWithSingleWord;

public class ReverseAString {

	public static void main(String[] args) {
		String s ="mysuru";
		
		//using extra variable
		String rev = "";
		for (int i = s.length()-1; i>=0 ; i--) {
			char ch = s.charAt(i);
			rev=rev+ch;	
			//without extra variable
			//System.out.print(ch);
		}
		System.out.println(rev);
	}

}
