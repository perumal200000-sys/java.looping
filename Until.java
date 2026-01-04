package Loop.intex;

import java.util.Scanner;

public class Until {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		char ch;
		
		do {
			System.out.println("Do you want to continue ? Yes or No");
			ch = sc.next().charAt(0);
			
		}while( ch == 'y');
		
		System.out.println("Stopped");
		sc.close();

	}

}
