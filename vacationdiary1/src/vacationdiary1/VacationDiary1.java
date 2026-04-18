//Brittany Romero, CIS406, Vacation Diary Part 1

package vacationdiary1;

import java.util.Scanner;

public class VacationDiary1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.println("Vacation Diary");
		System.out.println();
		
		System.out.print("Enter Date Vacation Started (mm/dd/yyyy): ");
		String dateStarted = input.nextLine();
		
		System.out.print("Enter City Visited: ");
		String city = input.nextLine();
		
		System.out.print("Enter Country Visited: ");
		String country = input.nextLine();
		
		System.out.print("Enter number of days: ");
		int numDays = input.nextInt();
		input.nextLine();
		
		System.out.print("Enter Mode of Travel (car, airplane, ship, train, bus): ");
		String modeOfTravel = input.nextLine();
		
		System.out.println();
		System.out.println("Details of your trip");
		System.out.println("Date: " + dateStarted);
		System.out.println("City: " + city);
		System.out.println("Country: " + country);
		System.out.println("Number of Days: " + numDays);
		System.out.println("Traveled By: " + modeOfTravel);
		System.out.println("Bye!!!");
		
		input.close();		

	}

}
