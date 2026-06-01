package OnlineJava;

public class ReverseArrayUsingAnotherArray {

	public static void main(String[] args) {
		
		// Using Extra array
		
		int[] arr = {10,20,30,40,50};
		int[] rev = new int[arr.length];
		int last = rev.length-1;
		for (int i = 0; i < arr.length; i++) {
			rev[last--] = arr[i];
		}
		for (int k : arr) {
			System.out.print(k+" ");
		}
		System.out.println();
		for (int j : rev) {
			System.out.print(j+" ");
		}
	}

}
