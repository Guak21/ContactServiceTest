import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContactTest {

	@Test
	void testContact() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		assertTrue(newContact.getContactID().equals("1234567890"));
		assertTrue(newContact.getFirstName().equals("Bradley"));
		assertTrue(newContact.getLastName().equals("Gualco"));
		assertTrue(newContact.getNumber().equals("1234567890"));
		assertTrue(newContact.getAddress().equals("121 Cedar St."));	
	}

	@Test
	void idIsTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678902", "Too", "Long", "1234567890", "144 Oak St.");
		});
	}
	
	@Test
	void firstNameIsTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "WayTooLongToBeInHash", "Long", "1234567890", "144 Oak St.");
		});
	}
	
	@Test
	void lastNameIsTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Too", "MuchTooLong", "1234567890", "144 Oak St.");
		});
	}
	
	@Test
	void numberIsTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Too", "Long", "12345678901", "144 Oak St.");
		});
	}
	
	@Test
	void addressIsTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Too", "Long", "1234567890", "144765 SouthEast Mulberry Avenue");
		});
	}
	
	@Test
	void idIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "Too", "Long", "1234567890", "144 Oak St.");
		});
	}
	
	@Test
	void firstNameIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", null, "Long", "1234567890", "144 Oak St.");
		});
	}
	
	@Test
	void lastNameIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Too", null, "1234567890", "144 Oak St.");
		});
	}
	
	@Test
	void numberIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Too", "Long", null, "144 Oak St.");
		});
	}
	
	@Test
	void addressIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Too", "Long", "1234567890", null);
		});
	}
	
	@Test
	void numberIsTooShort() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234567890", "Too", "Long", "1234567", "144 Oak St.");
		});
	}
	
	@Test
	void SetFirstNameIsValid() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		newContact.setFirstName("Brad");
		assertTrue(newContact.getFirstName().equals("Brad"));	
	}
	
	@Test
	void SetLastNameIsValid() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		newContact.setLastName("Reyes");
		assertTrue(newContact.getLastName().equals("Reyes"));	
	}
	
	@Test
	void SetNumberIsValid() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		newContact.setNumber("1234567899");
		assertTrue(newContact.getNumber().equals("1234567899"));	
	}
	
	@Test
	void SetAddressIsValid() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		newContact.setAddress("333 Third St.");
		assertTrue(newContact.getAddress().equals("333 Third St."));	
	}
	
	@Test
	void setFirstNameIsNotNull() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			newContact.setFirstName(null);
		});
	}
	
	@Test
	void setLastNameIsNotNull() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			newContact.setLastName(null);
		});
	}
	
	@Test
	void setNumberIsNotNull() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			newContact.setNumber(null);
		});
	}
	
	@Test
	void setAddressIsNotNull() {
		Contact newContact = new Contact("1234567890", "Bradley", "Gualco", "1234567890", "121 Cedar St.");
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			newContact.setAddress(null);
		});
	}
}
