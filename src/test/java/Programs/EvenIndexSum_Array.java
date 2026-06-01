package Programs;

public class EvenIndexSum_Array {

	public static void main(String[] args) {

		int arr[] = { 12, 33, 567, 85, 2, 9 };
		int sum =0;
		for (int i = 0; i < arr.length; i++) {
			if (i%2==0) {
				sum+=arr[i];
			}
		}
		System.out.println("Sum of even indexed elements in Array : " + sum);
	}

}
