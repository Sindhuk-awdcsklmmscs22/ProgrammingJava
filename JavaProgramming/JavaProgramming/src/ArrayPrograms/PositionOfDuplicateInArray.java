package ArrayPrograms;

public class PositionOfDuplicateInArray {

	public static void main(String[] args) {
		
		int[] a = {1,2,3,4,1,2,2,5,4,2};
		for (int i = 0; i < a.length; i++) {
			boolean appearedBefore = false;
			for (int k = 0; k < i; k++) {
                if (a[k] == a[i]) {
                	appearedBefore=true;
                    break;
                }
			}
			if (appearedBefore) {
				continue;
			}
			for (int j = i+1; j < a.length; j++) {
				if (a[i]==a[j]) {
					System.out.println(a[i]+" : "+j);
				}
			}
		}
	}
}
