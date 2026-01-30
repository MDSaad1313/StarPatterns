import java.util.*;


public class star1{

	public static void main(String[] args) {
	
	 int n =5;
		
	 	for(int i = 1; i <= n; i++) {
			
			for (int j = 1; j <= n; j++) {
				System.out.print("*");
			}		

			System.out.println();
	 }

	 System.out.println("-----------------------------------------------");
	 
	 for(int i1 = 1; i1 <= n; i1 ++ ) {

	 	for(int j1 = 1; j1 <= i1 ; j1++) {
		System.out.print("*");
		}
		System.out.println();
	 }
	
	 System.out.println("-----------------------------------------------");
	
	 for(int i2 = 1; i2 <= n; i2++) {
		
		 for(int k = 2; k <= i2 ; k++) {
		 System.out.print(" ");

		 }


	 	for(int j2 = n; j2 >= i2; j2-- ) {
		System.out.print("*");
		}

		System.out.println();
	 }

	 System.out.println("--------------------------------------");

	for(int i3 = 1; i3 <= n; i3++) {
		
		for(int k2  = n-i3; k2  > 0; k2--) {
			System.out.print(" ");
		}
		for(int j3 = 1; j3 <= i3; j3++) {
			System.out.print("*");
		}
		System.out.println();
	}
	
	for (int i4 =1; i4 <= n; i4++) {	
		for(int k3 = 2; k3 <= i4; k3++) {
			System.out.print(" ");
		}
		for(int l = n; l >= i4;  l-- ) {
			System.out.print("*");
		}
		System.out.println();
	}

System.out.println("------------------------------------------------------------------------------------------------");
		char ch = 'A';
		
	for(int i5 = 1; i5 <= n; i5++) {
		for(int j5 = 1; j5 <= i5; j5++) {
			System.out.print(ch+" ");
			ch++;
		}
		System.out.println();
	}

System.out.println("---------------------------------------------------------------------------------------------");
	int val = 1;
	for(int i6 = 1; i6 <= n; i6++) {
	
	
		for(int k6 = n-i6; k6 > 0; k6-- ) {
			System.out.print(" ");
		}
		for(int j6 = 1; j6 <= i6; j6++) {
			System.out.print(val+" ");
			val++;
		}
		System.out.println();
	}

System.out.println("---------------------------------------------------------");
	
	for(int i7 = 1; i7 <= n; i7++) {
	
		for(int k7 = 1; k7 <= i7; k7++ ) {
			System.out.print(" ");
		}
		
		for(int j7 = n-i7; j7 > 0; j7--) {
			System.out.print("*");
		}
		System.out.println();
	}	
	}
}
