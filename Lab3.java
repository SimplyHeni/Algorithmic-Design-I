/*
 * Written by Heni Patel
 */

import java.util.Scanner;

public class Lab3 {

	public static void main(String[] args) {
		
		// Array for temperature within 10 days
		double[] array = new double[10];
		
		//Ask user for temperature for 10 days
		System.out.println("This program will determine when the temperature is below average over 10 days. ");
		Scanner k = new Scanner(System.in);
		int days = 10;
				
		
		
		for(int i = 0; i < days; i++)
		{
			System.out.println("Please enter the temperature for day " + (i + 1));
			array[i] = k.nextDouble();
			System.out.println();
		}
		
		//Add temperatures together
		
		double sum = 0;
		
		for(int i = 0; i < days; i++)
		{
			sum += array[i];
		}
		// Divide the sum by the days to find average temperature
		
		double average = sum / days;
		System.out.println("The average temperature was " + average);
		
		// Print numbers and temperatures below average
		
		System.out.println("The days that were below average were: ");
		for( int i = 0; i < days; i++) {
		if(array[i] < average)
		{
			System.out.println("Day " + (i+1) + " with " + array[i]);
		}
		
		}
	}
}
		