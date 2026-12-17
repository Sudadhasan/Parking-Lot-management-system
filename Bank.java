
public class Bank extends Payment {
	private final String accountNumber;

	public Bank(double amount, String accountNumber) {
		super(amount);
		this.accountNumber = accountNumber;
	}

	@Override
	public void paymentDetails() {
		System.out.println("Payment Method : Bank");
		System.out.println("Amount Paid : Tk " + amount);
		System.out.println("Account Number : " + accountNumber);
	}
}
