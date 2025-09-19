package week2.day2assignment;

import java.util.Scanner;

public class FibonacciSeries {

	
/*	
 * 0123456
 * 0+1=1
	1+1=2
	1+2=3
	2+3=5
	3+5=8
	
	*/
	
	
	public static void main(String[] args) {
		
		//Create scanner object to read input from user
		Scanner sc = new Scanner(System.in);
		
		//Ask user to enter the range
		System.out.println("Enter the desired range :");
		
		//Store the user input to variable "num"
		int num = sc.nextInt();
		
		//Initiate the first 2 fibonacci numbers
		int n1= 0 , n2=1;
		
		//loop to generate and printg fibonacci series
		for (int i = 1; i <= num; i++) {
			
			System.out.println(n1+" ");
			
			//calculate the next term in series
			int n3 = n2+n1;
			
			//Update the values for next iteration
			n1=n2;
			n2=n3;	
			
			
		}
		

		
	}

}
