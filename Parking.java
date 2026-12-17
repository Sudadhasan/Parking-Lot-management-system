import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Parking {
	private final ArrayList<ParkingSlot> slots = new ArrayList<>();
	private final ArrayList<Vehicle> activeVehicles = new ArrayList<>();
	private static int ticketCounter = 1001;

	public Parking() {                                                          //making the slots
		for (int i = 1; i <= 15; i++) {
			slots.add(new ParkingSlot(String.format("B%02d", i), "Bike"));
		}
		for (int i = 1; i <= 10; i++) {
			slots.add(new ParkingSlot(String.format("C%02d", i), "Car"));
		}
		for (int i = 1; i <= 10; i++) {
			slots.add(new ParkingSlot(String.format("T%02d", i), "Truck"));
		}
	}

	public String createTicketId() {
		return "PK" + ticketCounter++;
	}

	public boolean hasAvailableSlot(String vehicleType) {                       //slot is available or not
		for (ParkingSlot slot : slots) {
			if (slot.getSlotType().equalsIgnoreCase(vehicleType) && !slot.isOccupied()) {
				return true;
			}
		}
		return false;
	}


	public boolean parkVehicle(Vehicle vehicle) {                               // Overloaded method 1: automatically chooses a free slot.
		for (ParkingSlot slot : slots) {
			if (slot.getSlotType().equalsIgnoreCase(vehicle.getVehicleType())
			        && !slot.isOccupied()) {
				return parkVehicle(vehicle, slot.getSlotId());                  //calling the other method after getting the slot
			}
		}
		System.out.println("Sorry, no slot is available for this vehicle.");
		return false;
	}


	public boolean parkVehicle(Vehicle vehicle, String slotId) {                // Overloaded method 2: parks in a particular slot.
		for (ParkingSlot slot : slots) {
			if (slot.getSlotId().equalsIgnoreCase(slotId)
			        && slot.getSlotType().equalsIgnoreCase(vehicle.getVehicleType())
			        && !slot.isOccupied()) {
				slot.occupy();
				vehicle.setSlotId(slot.getSlotId());
				activeVehicles.add(vehicle);
				printTicket(vehicle);
				return true;
			}
		}
		System.out.println("That slot is invalid, occupied, or for another vehicle type.");
		return false;
	}

	private void printTicket(Vehicle vehicle) {                                 //printing details
		System.out.println();
		System.out.println("========== PARKING TICKET ==========");
		System.out.println("Ticket ID : " + vehicle.getTicketId());
		vehicle.displayDetails();
		System.out.println("====================================");
	}

	public void showAvailableSlots() {                                          //printing unoccupied slots
		System.out.println();
		System.out.println("========== AVAILABLE SLOTS ==========");
		boolean found = false;
		for (ParkingSlot slot : slots) {
			if (!slot.isOccupied()) {
				System.out.print(slot.getSlotId() + "  ");
				found = true;
			}
		}
		if (!found) System.out.println("No slots are currently available.");
		else System.out.println();
		System.out.println("=====================================");
	}

	public void leaveVehicle(String ticketId) {
		for (int i = 0; i < activeVehicles.size(); i++) {
			Vehicle vehicle = activeVehicles.get(i);
			if (vehicle.getTicketId().equalsIgnoreCase(ticketId)) {
				LocalDateTime leavingTime = LocalDateTime.now();
				DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a"); //format time and date

				System.out.println();
				System.out.println("========== LEAVING DETAILS ==========");
				System.out.println("Ticket ID : " + vehicle.getTicketId());
				System.out.println("Vehicle Type : " + vehicle.getVehicleType());
				System.out.println("Vehicle Number : " + vehicle.getVehicleNumber());
				System.out.println("Parking Slot : " + vehicle.getSlotId());
				System.out.println("Start Time : " + vehicle.getEntryTime().format(format));
				System.out.println("Leaving Time : " + leavingTime.format(format));
				System.out.println("Paid Duration : " + vehicle.getDuration() + " hour(s)");
				System.out.println("Paid Amount : Tk " + vehicle.calculateFee(vehicle.getDuration()));
				System.out.println("Customer : " + vehicle.getCustomer().getName());
				System.out.println("Thank you for using our parking system!");
				System.out.println("=====================================");

				for (ParkingSlot slot : slots) {
					if (slot.getSlotId().equals(vehicle.getSlotId())) {
						slot.release();
						break;
					}
				}
				activeVehicles.remove(i);
				return;
			}
		}
		System.out.println("Invalid ticket ID. Please check and try again.");
	}
}