package Programs;

public class MaxFromOddIndexeElements {

	public static void main(String[] args) {

		int arr[] = { 12, 33, 567, 85, 2, 9 };
		int maxOdd =arr[1];
		for (int i = 0; i < arr.length; i++) {
			if (i%2!=0) {
				if (arr[i] > maxOdd) {
					maxOdd = arr[i];
                }

			}
		}
		System.out.println("Sum of even indexed elements in Array : " + maxOdd);
	}

}
