package Loop.intex;

import java.util.Scanner;

public class Valid_phn {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String num = "";
		
		while(num.length()!= 10) {
			System.out.println("Enter Your Mobile Number : ");
			num = sc.nextLine();
			
			if(num.length()!= 10) {
				System.out.println("Not A mobile Number");
			}
			
		}
		System.out.println("Your Mobile Number Register");
		sc.close();
	}

}
