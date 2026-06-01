package ArrayPrograms;

import java.util.Arrays;

public class LeftRotationOfArray {

	public static void main(String[] args) {
		int a[] = {1,2,3,4,5};
		int temp =a[0];
		int rotationCount = 3;
		System.out.println("Before rotation : "+Arrays.toString(a));
		for(int j=0 ; j<=rotationCount ; j++) {
			for (int i = 0; i < a.length-1; i++) {
				a[i]=a[i+1];
			}
		}
		a[a.length-1] = temp;
		System.out.println("After "+rotationCount+ " rotations : "+Arrays.toString(a));
	}

}
