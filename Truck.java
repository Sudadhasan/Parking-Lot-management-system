import java.time.LocalDateTime;

public class Truck extends Vehicle {
	public Truck(String number, LocalDateTime time, int duration,Customer customer, String ticketId) {
		super(number, time, duration, customer, ticketId);
	}

	@Override
	public String getVehicleType() {
		return "Truck";
	}

	@Override
	public double calculateFee(int duration) {
		return duration * 100.0;
	}
}