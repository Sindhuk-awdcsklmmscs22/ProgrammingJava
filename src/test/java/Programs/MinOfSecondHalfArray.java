package Programs;

public class MinOfSecondHalfArray {
	public static void main(String[] args) {

		int arr[] = { 11, 22, 33, 44 ,55,99};
		int min = arr[arr.length/2];
		for (int i = arr.length/2; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}	
		}
		System.out.println("min of array : "+min);
	}
}
