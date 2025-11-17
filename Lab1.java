/*
 * Written by Heni Patel
 */
import java.util.Scanner;
public class Lab1 {
	
	public static void main(String[] args) {
		Scanner k = new Scanner(System.in);
		System.out.println("What is your zodiac? Enter your birthday -- Month followed by Day as numbers.");
		
		int Month = k.nextInt();
		int Day = k.nextInt();
		
		//Check for valid month
		
		if((Month < 1) || (Month > 12)) {
			System.out.println("Invalid Month!");
			System.exit(0);
		}
		
		//Check for valid day for limited months
		
		else if((Month == 4) || (Month == 6) || (Month == 9) || (Month == 11)) {
			if((Day < 1) || (Day > 30)) {
				System.out.println("Invalid Day!");
				System.exit(0);
			}
		}
		//Check for invalid day for rest of the months
		
		else if((Month == 1) || (Month == 3) || (Month == 5) || (Month == 7) || (Month == 8) || (Month == 10) || (Month == 12)) {
			if((Day < 1) || (Day > 31) ) {
				System.out.println("Invalid Day!");
				System.exit(0);
			}
			//Check for feburary invalid days
		}
		else if(Month == 2) {
			if((Day < 1) || (Day > 29)) {
				System.out.println("Invalid Day!");
				System.exit(0);
			}
		}
		//Match up days and months for zodiac signs accordingly
		
		
		if((Month == 3 && Day >= 21) || (Month == 4 && Day<= 19)) {
			System.out.println("You are a Aries!"); 
		}
		else if((Month == 4 && Day >= 20) || (Month == 5 && Day <= 20)) {
			System.out.println("You are a Taurus!"); 
		}
		else if((Month == 5 && Day >= 21) || (Month == 6 && Day <= 20)) {
			System.out.println("You are a Gemini!");
		}
		else if((Month == 6 && Day >= 21) || (Month == 7 && Day <= 22)) {
			System.out.println("You are a Cancer!");
		}
		else if((Month == 7 && Day >= 23) || (Month == 8 && Day <= 22)) {
			System.out.println("You are a Leo!");
		}
		else if((Month == 8 && Day >= 23) || (Month == 9 && Day <= 22)) {
			System.out.println("You are a Virgo!");
		}
		else if((Month == 9 && Day >= 23) || (Month == 10 && Day <= 22)) {
			System.out.println("You are a Libra!");
		}
		else if((Month == 10 && Day >= 23) || (Month == 11 && Day <= 21)) {
			System.out.println("You are a Scorpio!"); 
		}
		else if((Month == 11 && Day >= 22) || (Month == 12 && Day <= 21)) {
			System.out.println("You are a Sagittarius!");
		}
		else if((Month == 12 && Day >= 22) || (Month == 1 && Day <= 19)) {
			System.out.println("You are a Capricorn!"); 
		}
		else if((Month == 1 && Day >= 20) || (Month == 2 && Day <= 18)) {
			System.out.println("You are a Aquarius!"); 
		}
		else if((Month == 2 && Day >= 19) || (Month == 3 && Day <= 20)) {
			System.out.println("You are a Pisces!");
		}
		else {
			System.out.println("Invalid!");
		}
}	
}
	
