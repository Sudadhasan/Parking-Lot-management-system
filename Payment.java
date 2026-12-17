public abstract class Payment {
	protected final double amount;

	public Payment(double amount) {
		this.amount = amount;
	}

	public double getAmount() {
		return amount;
	}

	public abstract void paymentDetails();
}
