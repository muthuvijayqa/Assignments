package week2.day2assignment;

import java.util.Scanner;

public class IsPrime {

	public static void main(String[] args) {
		
		//create scanner object to get input from user
		Scanner sc = new Scanner(System.in);
		
		//ask the user to enter the number
		System.out.println("Enter your number: ");
		
		//Store the user input in variable "n"
		int n = sc.nextInt();
		
		//Variable count is declared to store the number of factors
		int count = 0;
		
		// A number less than or equal to 1 is not a prime number
	 if(n>1) {
		 
		 //Loop to check how many numbers divide n completely
		for (int i = 1; i <=n; i++) {
			
			if (n%i==0) {
				
				count++; //Count+1 if i is divisor on n.
				
			}
			
		}
		 
		//if the number has exactly two divisor (1 and itself), its a Prime
		 if (count==2) {
			 
			 System.out.println("The given number is a prime number");
			
		}
		 //if number has more than 2 divisors, its not a prime number
		 else {
				
				System.out.println("The given number is not a prime number");
			}
		 
			
		
		} 
	//close the driver
	 sc.close();

	}

}
