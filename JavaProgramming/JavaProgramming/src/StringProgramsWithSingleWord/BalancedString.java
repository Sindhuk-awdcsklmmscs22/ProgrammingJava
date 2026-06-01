package StringProgramsWithSingleWord;

import java.util.ArrayList;

public class BalancedString {

	public static void main(String[] args) {
		
		String s = "{[()]}{";
		ArrayList<Character> list =  new ArrayList<Character>();
		for (int i = 0; i < s.length(); i++) {
			if (list.size()>0 && 
					(s.charAt(i)==')' && list.get(list.size()-1)=='(')
					|| (s.charAt(i)==']' && list.get(list.size()-1)=='[')
					|| (s.charAt(i)=='}' && list.get(list.size()-1)=='{')) {
				list.remove(list.get(list.size()-1));
			} else {
				list.add(s.charAt(i));
			}
		}
		if (list.isEmpty()) {
			System.out.println(s+" Balanced String");
		} else {
			System.out.println(s+" not a Balanced String");
		}
		/**
		 * String s = "({[]}){";
    boolean flag = true;
    char arr[] = s.toCharArray();
    for(int i=0; i<arr.length; i++){
        char ch = arr[i];
        for(int j=1+1; j<arr.length; j++){
            char ch1 = arr[j];
            if((ch=='[' && ch1==']' || 
            ch=='{'&& ch1=='}' ||
            ch=='('&&ch1==')')&& (i+j%2==1)){
                arr[i] = 'S';
                arr[j] = 'S';
            }
        }
    }
    for(int i=0; i<arr.length; i++){
        if(arr[i]!=0){
            flag=false;
        }
    }
    if(flag)
        System.out.println("unbalanced");
    else
        System.out.println("Balanced String");
		 **/
	}

}
