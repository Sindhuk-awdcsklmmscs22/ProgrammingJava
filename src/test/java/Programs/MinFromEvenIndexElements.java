package Programs;

public class MinFromEvenIndexElements {

	public static void main(String[] args) {
		
		int arr[] = { 12, 33, 567, 85, 2, 9 };
		int minEven =arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (i%2==0) {
				if (arr[i] < minEven) {
					minEven = arr[i];
                }

			}
		}
		System.out.println("Sum of even indexed elements in Array : " + minEven);
	}

}
