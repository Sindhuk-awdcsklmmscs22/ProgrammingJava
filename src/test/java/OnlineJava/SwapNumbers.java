package OnlineJava;

public class SwapNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
		int b = 50;
		System.out.println("Before Swap : ");
		System.out.println("a : "+a+" b : "+b);
		
		a = a+b;
		b = a-b;
		a = a-b;
		
		System.out.println("After Swap : ");
		System.out.println("a : "+a+" b : "+b);
		
	}

}
