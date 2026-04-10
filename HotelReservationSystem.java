package hotelReservationSystem;

import java.util.Scanner;
 
public class HotelReservationSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int hotel[][] = new int [7][5];
		int choice; 
		
		while (true) {
			System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
			System.out.println("1. View Rooms");
			System.out.println("2. Check in");
			System.out.println("3. Check Out");
			System.out.println("4. Exit");
			System.out.println("Enter choice: ");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				System.out.println("\nRoom Status: ");

				for(int i = 6; i >= 0; i--) {
					System.out.println("Floor " + (i + 1) + ": "); 
					for  (int j = 0; j < 5; j++) {
						System.out.println("[" + hotel[i][j] + "]");
				}
				System.out.println();
			}
			break; 
		
			case 2:
				System.out.println("Enter floor (1-7): ");
				int floorIn = sc.nextInt();
				System.out.println("Enter room (1-5): ");
				int roomIn = sc.nextInt();
				
				if(floorIn < 1 || floorIn > 7 || roomIn < 1 || roomIn > 5) { 
					System.out.println("Invalid floor or room number!");
					break;
				}
				
				if (hotel[floorIn - 1] [roomIn - 1] == 0) {
					hotel[floorIn - 1] [roomIn - 1] = 1;
					System.out.println("Check-in successful!");
				} else {
					System.out.println("Room already occupied!");
				}
				break;
				
			case 3:
				System.out.println("Enter floor (1-7): ");
				int floorOut = sc.nextInt();
				System.out.println("Enter room (1-5): ");
				int roomOut = sc.nextInt();
				
				if(floorOut < 1 || floorOut < 7 || roomOut < 1 || roomOut < 5) {
					System.out.println("Invalid floor or room number!");
					break; 
				}
				if (hotel[floorOut - 1] [roomOut - 1] == 1) {
					hotel[floorOut - 1] [roomOut - 1] = 0;
					System.out.println("Check-out Successful!");
				} else { 
					System.out.println("Room already empty!");
				}
				break; 
			case 4: 
				System.out.println("Thank you for using the system!");
				sc.close();
				return;
			default: 
				System.out.println("Invalid choice! Try again. ");
		    }
		}
	}
}