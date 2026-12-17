public class ParkingSlot {
	private final String slotId;
	private final String slotType;
	private boolean occupied;

	public ParkingSlot(String slotId, String slotType) {
		this.slotId = slotId;
		this.slotType = slotType;
		this.occupied = false;
	}

	public String getSlotId() {
		return slotId;
	}
	public String getSlotType() {
		return slotType;
	}
	public boolean isOccupied() {
		return occupied;
	}

	public void occupy() {
		occupied = true;
	}
	public void release() {
		occupied = false;
	}
}
