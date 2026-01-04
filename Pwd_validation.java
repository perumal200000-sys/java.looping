package Loop.intex;

import java.util.Scanner;

public class Pwd_validation {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String pwd = "";
		
		while(pwd.length() < 8){
			System.out.println("Enter Password : ");
			pwd =  sc.nextLine();
			
			if(pwd.length() < 8){
				System.out.println(" Invalid User");
		}
	}
		System.out.println("Access Granted");
		sc.close();

	
	}

}
