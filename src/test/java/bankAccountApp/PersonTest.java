package bankAccountApp;

import static org.junit.Assert.*;
import org.junit.Test;

public class PersonTest {
	// 1. Happy Path: Test successful creation of a Person
    // This covers the constructor and the getters
    @Test
    public void testPersonCreationSuccess() throws Exception {
        Person p = new Person("John", 'M', 30, 80.0f, 1.80f, "Brown", "Blue", "john@email.com");
        
        assertEquals("John", p.getName());
        assertEquals('M', p.getGender());
        assertEquals(30, p.getAge());
        assertEquals("john@email.com", p.getEmail());
    }

    // 2. Edge Case: Test invalid gender
    // This covers the "validateGender" method and the exception logic
    @Test(expected = Exception.class)
    public void testInvalidGender() throws Exception {
        // 'X' is not valid in the code, so this SHOULD throw an Exception
        new Person("Alien", 'X', 99, 50.0f, 1.0f, "Green", "Black", "alien@space.com");
    }
}
