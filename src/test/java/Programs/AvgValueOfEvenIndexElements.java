package Programs;

public class AvgValueOfEvenIndexElements {

	public static void main(String[] args) {

		int arr[] = { 12, 33, 567, 85, 2, 9 };
		double sum = 0;
		double avg =0.0;
		double count =0;
		for (int i = 0; i < arr.length; i++) {
			if (i%2==0) {
				count++;
				sum+=arr[i];
			}
			avg = sum/count;
		}
		System.out.println("Avg of even indexed elements in Array : " + avg);
	}

}
