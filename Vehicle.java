import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Vehicle {
	private final String vehicleNumber;
	private final LocalDateTime entryTime;
	private final int duration;
	private final Customer customer;
	private final String ticketId;
	private String slotId;

	public Vehicle(String vehicleNumber, LocalDateTime entryTime, int duration,
	               Customer customer, String ticketId) {
		this.vehicleNumber = vehicleNumber;
		this.entryTime = entryTime;
		this.duration = duration;
		this.customer = customer;
		this.ticketId = ticketId;
	}
//all the getters
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public LocalDateTime getEntryTime() {
		return entryTime;
	}
	public int getDuration() {
		return duration;
	}
	public Customer getCustomer() {
		return customer;
	}
	public String getTicketId() {
		return ticketId;
	}
	public String getSlotId() {
		return slotId;
	}
//setter
	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}

	public abstract String getVehicleType();
	public abstract double calculateFee(int duration);

	public void displayDetails() {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a");
		System.out.println("Vehicle Type : " + getVehicleType());
		System.out.println("Vehicle Number : " + vehicleNumber);
		System.out.println("Parking Slot : " + slotId);
		System.out.println("Start Time : " + entryTime.format(format));
		System.out.println("Duration : " + duration + " hour(s)");
		customer.customerDetails();
	}
}
