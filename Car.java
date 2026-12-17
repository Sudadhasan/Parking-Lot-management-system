import java.time.LocalDateTime;

public class Car extends Vehicle {
	public Car(String number, LocalDateTime time, int duration,
	           Customer customer, String ticketId) {
		super(number, time, duration, customer, ticketId);
	}

	@Override
	public String getVehicleType() {
		return "Car";
	}

	@Override
	public double calculateFee(int duration) {
		return duration * 100.0;
	}
}
