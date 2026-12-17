*import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
	private static final Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
		Parking parking = new Parking();
		boolean running = true;
//this is main menu section and input.
		while (running) {
			System.out.println();
			System.out.println("========== PARKING SYSTEM ==========");
			System.out.println("1. Park Vehicle");
			System.out.println("2. Leave Vehicle");
			System.out.println("3. Show Available Slots");
			System.out.println("4. Exit");
			System.out.println("====================================");
			System.out.println();
			System.out.print("Enter your choice: ");

			int choice = readInt();

			switch (choice) {
			case 1:
				parkMenu(parking);
				break;
			case 2:
				System.out.print("Enter Ticket ID: ");
				parking.leaveVehicle(input.nextLine().trim());
				break;
			case 3:
				parking.showAvailableSlots();
				break;
			case 4:
				running = false;
				System.out.println("Thank you. Goodbye!");
				break;
			default:
				System.out.println("Invalid choice. Please select 1-4.");
			}
		}
		input.close();
	}
//this is the parking menu section for online and offline.
	private static void parkMenu(Parking parking) {
		System.out.println();
		System.out.println("1. Park Now");
		System.out.println("2. Book Parking");
		System.out.print("Choose an option: ");
		int option = readInt();


		for(;;) {
			if (option != 1 && option != 2) {
				System.out.println("Invalid option.");
				System.out.println("Please Try Again : ");
				option = readInt();
			}
			else break;
		}

		System.out.println();
		System.out.println("Vehicle Type: 1. Bike  2. Car  3. Truck");
		System.out.print("Choose vehicle type: ");
		int typeChoice = readInt();

		String type;
		switch (typeChoice) {
		case 1:
			type = "Bike";
			break;
		case 2:
			type = "Car";
			break;
		case 3:
			type = "Truck";
			break;
		default://Marking this line to change.
			System.out.println("Invalid vehicle type.");
			//System.out.println("Please Try Again : ");
			//typeChoice = readInt();
			return;
		}
//this part is connected to parking to save and check the slots.
		if (!parking.hasAvailableSlot(type)) {
			System.out.println("No available " + type + " slot.");
			return;
		}

		LocalDateTime startTime;
		if (option == 1) {
			startTime = LocalDateTime.now();
			System.out.println("Parking start time: " + startTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm")));
		} else {
			startTime = readBookingDateTime();
			if (startTime == null) return;
			if (startTime.isBefore(LocalDateTime.now())) {
				System.out.println("Booking time cannot be in the past.");
				return;
			}
		}

		System.out.print("Enter parking duration (hours): ");
		int duration = readInt();

		for(;;) {
			if (duration <= 0) {
				System.out.println("Duration must be greater than zero.");
				System.out.print("Please Enter parking duration Again (hours): ");
				duration = readInt();
			}
			else break;
		}
//Here all the vehicle infos are taken.
		System.out.print("Enter vehicle number: ");
		String vehicleNumber = input.nextLine().trim();
		System.out.print("Enter customer name: ");
		String name = input.nextLine().trim();
		System.out.print("Enter phone number: ");
		String phone = input.nextLine().trim();
		System.out.print("Enter driving license number: ");
		String license = input.nextLine().trim();

		Customer customer = new Customer(name, phone, license);
		String ticketId = parking.createTicketId();
		Vehicle vehicle;

		if (type.equals("Bike")) {
			vehicle = new Bike(vehicleNumber, startTime, duration, customer, ticketId);
		} else if (type.equals("Car")) {
			vehicle = new Car(vehicleNumber, startTime, duration, customer, ticketId);
		} else {
			vehicle = new Truck(vehicleNumber, startTime, duration, customer, ticketId);
		}
//payment section
		double amount = vehicle.calculateFee(duration);
		System.out.println();
		System.out.println("Total Payment: Tk " + amount);
		System.out.println("1. MFS");
		System.out.println("2. Bank");
		System.out.print("Select payment method: ");
		int paymentChoice = readInt();
		System.out.print("Enter account number: ");
		String account = input.nextLine().trim();

		try {
			Payment payment;
			if (paymentChoice == 1) {
				payment = new MFS(amount, account);
			} else if (paymentChoice == 2) {
				payment = new Bank(amount, account);
			} else {
				System.out.println("Invalid payment method.");
				return;
			}

			payment.paymentDetails();
			// The slot will get bookrd after all the payment information is provided are valid .
			parking.parkVehicle(vehicle);
		} catch (IllegalArgumentException e) {
			System.out.println("Payment failed: " + e.getMessage());
			System.out.println("Please start the parking process again.");
		}
	}
//try cach is use
	private static LocalDateTime readBookingDateTime() {
		System.out.print("Enter booking date and time (dd/MM/yyyy HH:mm): ");
		String value = input.nextLine().trim();
		try {
			DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
			return LocalDateTime.parse(value, format);
		} catch (Exception e) {
			System.out.println("Invalid date/time. Example: 05/12/2026 14:30");
			return null;
		}
	}

//mark used int the main function for ints error.
	private static int readInt() {
		while (true) {
			try {
				int number = Integer.parseInt(input.nextLine().trim());
				return number;
			} catch (NumberFormatException e) {
				System.out.print("Please enter a valid number: ");
			}
		}
	}
}
