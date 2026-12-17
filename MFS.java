
public class MFS extends Payment {
	private final String accountNumber;

	public MFS(double amount, String accountNumber) {
		super(amount);
		this.accountNumber = accountNumber;
	}

	@Override
	public void paymentDetails() {
		System.out.println("Payment Method : MFS");
		System.out.println("Amount Paid : Tk " + amount);
		System.out.println("Account Number : " + accountNumber);
	}
}
