package ArrayPrograms;

import java.util.LinkedHashSet;

public class SumOfElementsEqualToTargetSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {0,1,2,5,7,9,8};
		int sum =9 ;
		LinkedHashSet<String> set = new LinkedHashSet<String>();
		for (int i = 0; i < a.length-1; i++) {
			for (int j = i+1; j < a.length; j++) {
				if (a[i]+a[j]==sum && i<j) {
					set.add("("+a[i]+","+a[j]+")");
				} 
			}
		}
		System.out.println(set);
	}
}
