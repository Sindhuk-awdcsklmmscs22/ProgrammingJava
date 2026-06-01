package Programs;

public class SumOfSecondHalfArray {

	public static void main(String[] args) {

		int arr[] = { 11, 22, 33, 44 ,55,11};
		int sum = 0;
		for (int i = arr.length/2; i < arr.length; i++) {
			sum += arr[i];		
		}
		System.out.println("sum of array : "+sum);
	}

}
