
public class Contact {
	private final String contactID; //contactID is final and cannot be changed
	private String firstName;
	private String lastName;
	private String number;
	private String address;
	
	public Contact(String contactID, String firstName, String lastName, String number, String address) {
		//checks contactID for null or greater than 10 char
		if (contactID == null || contactID.length() > 10) {
			throw new IllegalArgumentException("Contact ID cannot be null and must be 10 characters or fewer");
			
		}
		this.contactID = contactID;
		
		//checks if first name is null or greater than 10 char
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("First name cannot be null and must be 10 characters or fewer");
	
		}
		this.firstName = firstName;
		
		//checks if last name is null or greater than 10 char
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Last name cannot be null and must be 10 characters or fewer");
	
		}
		this.lastName = lastName;
		
		//checks if number is equal to 10 char exactly or if null
		if (number == null || number.length() != 10) {
			throw new IllegalArgumentException("Number cannot be null and must be exactly 10 characters");
			
		}
		this.number = number;
		
		//checks if address is null or 30 characters or fewer
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Address cannot be null and must be 30 characters of fewer");
		}
		this.address = address;
	}	

	//Getters
	public String getContactID() {
		return contactID;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public String getNumber() {
		return number;
	}
	public String getAddress() {
		return address;
	}
	
	//Setters
	public void setFirstName(String firstName) {
		//checks if first name is null or greater than 10 char
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("First name cannot be null and must be 10 characters or fewer");
			
		}
		this.firstName = firstName;
	}
				
	public void setLastName(String lastName) {
		//checks if last name is null or greater than 10 char
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Last name cannot be null and must be 10 characters or fewer");
			
		}
		this.lastName = lastName;
	}
		
	public void setNumber(String number) {
		//checks if number is equal to 10 char exactly or if null
		if (number == null || number.length() != 10) {
			throw new IllegalArgumentException("Number cannot be null and must be exactly 10 characters");
					
		}
		this.number = number;
	}
	
	public void setAddress(String address) {
		//checks if address is null or 30 characters or fewer
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Address cannot be null and must be 30 characters of fewer");
		}
		this.address = address;
	}
}

