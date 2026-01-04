package Loop.intex;

import java.util.Scanner;

public class While_loop {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int c_pin = 5874;
		int pin = 0;
		
		while( c_pin != pin) {
			System.out.println("Enter Your Pin : ");
			pin = sc.nextInt();
			
			if( c_pin != pin) {
				System.out.println("Wrong pin try Again...");
			}
		}
		System.out.println("Access Granted");
		sc.close();
	}

}
