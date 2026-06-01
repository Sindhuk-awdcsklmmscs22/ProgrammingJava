package OnlineJava;

public class ReverseArrayBySwapping {

	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40,50};
		for(int a : arr) {
			System.out.print(a+" ");
		}
		int last = arr.length-1;
		for (int i = 0; i < arr.length/2; i++) {
			int temp = arr[i];
			arr[i]=arr[last];
			arr[last--]=temp;
		}
		System.out.println();
		for (int x : arr) {
			System.out.print(x+" ");
		}
	}

}
