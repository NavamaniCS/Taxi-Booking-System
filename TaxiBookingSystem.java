package TaxiBooking;
import java.util.*;
public class TaxiBookingSystem {
	
	static List<Taxi> taxis = new ArrayList<>();
	
	static Scanner sc = new Scanner(System.in);
	
	static int customercounter =1;
	
	public static void main(String[] args) {
		System.out.println("Enter the Taxi NO : ");
		int numTaxis = sc.nextInt();
		intializeTaxis(numTaxis);
		
		while(true) {
			System.out.println("\n1. Book Taxi \n2. Display Taxi \n3. Exit");
			System.out.println("Enter your Choice: ");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				bookTaxi();
				break;
				
			case 2:
				displayTaxi();
				break;
			
			case 3:
				System.out.println("Existing...");
				return;
			default:
				System.out.println("Invalid Choice. Try again");
				
			}
		}
	}
	public static void intializeTaxis(int n) {
		for (int i = 1; i <=n ; i++) {
			taxis.add(new Taxi(i));
			
		}
	}
	public static void bookTaxi() {
		int customerId = customercounter++;
		
		char pickup;
		while(true) {
		System.out.println("Enter pickup point(A-F): ");
		pickup = sc.next().toUpperCase().charAt(0);
		
		if(pickup >= 'A' && pickup <='F' ) {
			break;
		}else {
			System.out.println("Enter valid location");
			
		}
		}
		char drop;
		while(true) {
		System.out.println("Enter drop point(A-F) :");
		
		
		drop = sc.next().toUpperCase().charAt(0);
		if(drop >='A' && drop <='F') {
		if(drop != pickup) {
			break;
		}else {
			System.out.println("Not same in pickup and drop");
		} 
			
		}
		else {
			System.out.println("Enter Valid Location");
		}
		}
		System.out.println("Enter pickup Time");
		int pickupTime = sc.nextInt();
		
		
		
		Taxi selectedTaxi = null; //not select any taxi
		int minDistance = Integer.MAX_VALUE;
		
		for(Taxi taxi : taxis) {
			if(taxi.isAvailable(pickupTime)) {
				int distance = Math.abs(taxi.currentPoint-pickup);
				
//select taxi with min distance or low earnings if distance are equal
				if(distance < minDistance || (distance == minDistance && taxi.totalEarnings < selectedTaxi.totalEarnings)) {
					selectedTaxi = taxi;
					minDistance = distance;
				}
			}
		}
		if(selectedTaxi == null) {
			System.out.println("Booking Rejected");
			return;
			
		}
		int dropTime = pickupTime + Math.abs(drop - pickup);
		int amount = selectedTaxi.CalculateEarnings(pickup, drop);
		int bookingId = selectedTaxi.bookings.size()+1;
		
		
		Booking booking = new Booking(bookingId, customerId, pickup, drop, pickupTime, dropTime, amount);
		selectedTaxi.addBooking(booking);
		System.out.println("Taxi  "+selectedTaxi.id+ "  is allocated");
		
	}
	public static void displayTaxi() {
		for(Taxi taxi: taxis) {
			System.out.println("Taxi-"+taxi.id  + "Total Earnings: Rs." + taxi.totalEarnings);
			
		
		}
	}

}
