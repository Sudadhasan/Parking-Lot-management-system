import java.time.LocalDateTime;

public class Bike extends Vehicle {
	public Bike(String number, LocalDateTime time, int duration,Customer customer, String ticketId) {
		super(number, time, duration, customer, ticketId);
	}

	@Override
	public String getVehicleType() {
		return "Bike";
	}

	@Override
	public double calculateFee(int duration) {
		return duration * 50.0;
	}
}
