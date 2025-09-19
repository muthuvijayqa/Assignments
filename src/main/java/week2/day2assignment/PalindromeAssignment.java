package week2.day2assignment;

import java.util.Scanner;

public class PalindromeAssignment {

	public static void main(String[] args) {
		
		//Create scanner object to read the input from user
		Scanner sc = new Scanner(System.in);
		
		//Ask user to enter the number
		System.out.println("Enter your number: ");
		
		//Store the userinput to variable "num"
		int num = sc.nextInt();
		
		//Declare and initiate rev variable to store the reversed number
		int rev = 0;
		
		//loop to get the reversed number
		for(int i=num;i>0;i=i/10) {
			
			// Rev*10 shifts the digits in rev to one place in left 
			//i%10 gets the last digit of the num
			rev = rev*10+(i%10);
		}
		
		//Check if original number and reversed number are same
		if (num==rev) {
			
			System.out.println("The given number is a palindrome");
			
		}else {
			System.out.println("The given number is not a plaindrome");
		}
		
		
	}

}	
