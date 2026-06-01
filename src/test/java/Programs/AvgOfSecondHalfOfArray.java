package Programs;

public class AvgOfSecondHalfOfArray {
	public static void main(String[] args) {

		int arr[] = { 11, 22, 33, 44 };
		double sum = 0;
		double avg = 0;
		int count =0;
		for (int i = arr.length/2; i < arr.length; i++) {
			count++;
			sum += arr[i];
		}
		avg = sum/count;
		System.out.println("avg of array : "+avg);

	}
}
