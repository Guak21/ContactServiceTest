import java.util.HashMap;
import java.util.Map;

public class ContactService {
	private Map<String, Contact> contacts;  //defines a Map with String (unique ID) and Contact info
	public ContactService() {
		contacts = new HashMap<>();  //constructs a new HashMap
	}
	
	//adds a new contact ID
	public boolean addContact(Contact contact) {
		if (contacts.containsKey(contact.getContactID())) {
			System.out.println("Contact with this ID already exists.");
			return false;
		}
		contacts.put(contact.getContactID(), contact);
		return true;
	}
	
	// deletes a contact
	public boolean deleteContact(String contactID) {
		if (contacts.remove(contactID) != null) {
			return true;
		}
		else {
			System.out.println("Contact not found.");
			return false;
		}
	}
	
	//updates first name
	public boolean updateFirstName(String contactID, String newFirstName) {
		Contact contact = contacts.get(contactID);
		if (contact != null) {
			contact.setFirstName(newFirstName);
			return true;
		}
		System.out.println("Contact not found.");
		return false;
	}
	
	//updates last name
	public boolean updateLastName(String contactID, String newLastName) {
		Contact contact = contacts.get(contactID);
		if (contact != null) {
			contact.setLastName(newLastName);
			return true;
		}
		System.out.println("Contact not found.");
		return false;
	}
	
	//updates number
	public boolean updateNumber(String contactID, String newNumber) {
		Contact contact = contacts.get(contactID);
		if (contact != null) {
			contact.setNumber(newNumber);
			return true;
		}
		System.out.println("Contact not found.");
		return false;
	}
	
	//updates address
	public boolean updateAddress(String contactID, String newAddress) {
		Contact contact = contacts.get(contactID);
		if (contact != null) {
			contact.setAddress(newAddress);
			return true;
		}
		System.out.println("Contact not found.");
		return false;
	}
	
	//get contact
	public Contact getContact(String contactID) {
		return contacts.get(contactID);
	}
}
