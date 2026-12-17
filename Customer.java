public class Customer {
	private final String name;
	private final String phone;
	private final String licenseNumber;

	public Customer(String name, String phone, String licenseNumber) {
		this.name = name;
		this.phone = phone;
		this.licenseNumber = licenseNumber;
	}

	public String getName() {
		return name;
	}
	public String getPhone() {
		return phone;
	}
	public String getLicenseNumber() {
		return licenseNumber;
	}

	public void customerDetails() {
		System.out.println("Customer Name : " + name);
		System.out.println("Phone Number : " + phone);
		System.out.println("Driving License : " + licenseNumber);
	}
}
