package Task;

import java.util.Iterator;
import java.util.TreeSet;

public class StringsInAscending {

	public static void main(String[] args) {

		String[] s = {"Java", "Java1", "Malayam", "Apple"};
		
		TreeSet<String> ts=new TreeSet<String>();
		
		for(int i=0;i<s.length;i++)
		{
			System.out.println(s[i]);
			
			ts.add(s[i]);
		}
		
		System.out.println(ts);
		
//		for (int i = 0; i < s.length; i++) {
//			for (int j = i+1; j < s.length; j++) {
//				if (s[i].compareTo(s[j])>0) {
//					String temp = s[i];
//					s[i] = s[j];
//					s[j] = temp;
//			}
//		}
//		}
//		for(String str : s) {
//			System.out.print(str+ " ");
//		}

	}

}

