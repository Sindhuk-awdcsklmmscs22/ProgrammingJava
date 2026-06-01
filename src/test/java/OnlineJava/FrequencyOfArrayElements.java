package OnlineJava;

public class FrequencyOfArrayElements {

	public static void main(String[] args) {
		
		int[] arr = {10,20,10,40,30,30};

		for (int i = 0; i < arr.length; i++) {
			int count =1;
			int value = arr[i];
			if (value!=-1) {
				for (int j = i+1; j < arr.length; j++) {
					if (value==arr[j]) {
						count++;
						arr[j]=-1;
					}
				}
				System.out.println(value+"---------->"+count);
			}
			
		}
	}

}
