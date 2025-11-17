/*
 * Written by Heni Patel
 */

import java.util.Scanner;
public class Lab2 {

	public static void main(String[] args) {
		Scanner k = new Scanner(System.in);
		
		// Ask user for a value to represent the size of the triangle
		// Make sure it is positive and  greater than 0
		
		System.out.println("Put in a number that is positive and greater than 0 for the size of a triangle ");

		// Set up integer
		int number = k.nextInt();
		
		
		// Check for a valid number
		if(number <= 0) {
			System.out.println("Error");
			System.exit(0);
		}
		
		//Set up for loop for input going up in size
		
		for(int j = 1; j <= number; j++)
		{
			for(int i = 1; i <= j; i++)
			
		{
			System.out.print("*");
		}
			System.out.println(" ");
			
		}
		
		//set up for loop for input going back down in size
		
		for(int j = number - 1; j >= 1; j--)
		{
			for(int i = j; i >=1; i--)
			{
				System.out.print("*");
			}
			System.out.println(" ");
		}
	}
}
