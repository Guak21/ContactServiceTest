import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

	@Test
	void canAddContacts() {
		
		ContactService contactService = new ContactService();
		
		Contact contact1 = new Contact("1234", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		Contact contact2 = new Contact("4567", "Maria", "Gualco", "1234567891", "333 Oak St.");
		
		boolean addedFirst = contactService.addContact(contact1);
		boolean addedSecond = contactService.addContact(contact2);
		
		assertTrue(addedFirst, "First contact should be added successfully");
		assertTrue(addedSecond, "Second contact should be added successfully");
	}
	
	@Test
	void canDeleteContacts() {
		ContactService contactService = new ContactService();
		
		Contact contact1 = new Contact("1234", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		contactService.addContact(contact1);
		boolean deleteContact1 = contactService.deleteContact("1234");
		assertTrue(deleteContact1, "Contact1 should be deleted.");
		assertNull(contactService.getContact("1234"), "Contact should be null.");
	}
	
	@Test
	void canUpdateContacts() {
		ContactService contactService = new ContactService();
		
		Contact contact1 = new Contact("1234", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		contactService.addContact(contact1);
		
		boolean updateFirstName = contactService.updateFirstName("1234", "Brad");
		boolean updateLastName = contactService.updateLastName("1234", "Reyes");
		boolean updateNumber = contactService.updateNumber("1234", "9876543210");
		boolean updateAddress = contactService.updateAddress("1234", "999 Walnut St.");
		
		assertTrue(updateFirstName, "Update of first name should be successful.");
		assertTrue(updateLastName, "Update of first name should be successful.");
		assertTrue(updateNumber, "Update of first name should be successful.");
		assertTrue(updateAddress, "Update of first name should be successful.");
	}

	@Test
	void canNotAddDuplicateContactID() {
		ContactService contactService = new ContactService();
		
		Contact contact1 = new Contact("1234", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		Contact contact2 = new Contact("1234", "Maria", "Gualco", "1234567891", "333 Oak St.");
		
		boolean firstContact = contactService.addContact(contact1);
		boolean secondContact = contactService.addContact(contact2);
		
		assertTrue(firstContact, "First contact should be added successfully.");
		assertFalse(secondContact, "Second contact with duplicate ID should fail.");
	}
	
	@Test
	void testGetContactNotFound() {
		ContactService contactService = new ContactService();
		Contact contact1 = contactService.getContact("1111");
		assertNull(contact1, "Getting non-matched contactID should return null.");
	}
	
	@Test
	void testDeleteContactNotFound() {
		ContactService contactService = new ContactService();
		boolean noMatch = contactService.deleteContact("1111");
		assertFalse(noMatch, "Deleting non-matched contactID should return false.");
	}
	
	@Test
	void updateNonMatchedContactID() {
		ContactService contactService = new ContactService();
		boolean noMatchFirstName = contactService.updateFirstName("1111", "Paul");
		boolean noMatchLastName = contactService.updateLastName("1111", "Bunyon");
		boolean noMatchNumber = contactService.updateNumber("1111", "9874563210");
		boolean noMatchAddress = contactService.updateAddress("1111", "98 Sycamore St.");
		
		assertFalse(noMatchFirstName, "Update on non-matched ID for First name should be false.");
		assertFalse(noMatchLastName, "Update on non-matched ID for Last name should be false.");
		assertFalse(noMatchNumber, "Update on non-matched ID for Number should be false.");
		assertFalse(noMatchAddress, "Update on non-matched ID for Address should be false.");
	}
	
}
