package Loop.intex;

import java.util.Scanner;

public class Menu {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int num ;
		
		do {
			System.out.println("1.Add");
			System.out.println("2.Sub");
			System.out.println("3.Exit");
			System.out.println("Enter a number : ");
			num = sc.nextInt();
			
		if( num == 1) {
			System.out.println("Addition selected");
		}else if(num == 2) {
			System.out.println("Subtrsction Selected");		
		}
		
		}while( num != 3); 
		
		System.out.println("Exit the program");
		sc.close();
		}

	}


