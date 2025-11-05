import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PhoneBookTest {
    @Test
    public void shouldReturnOneAfterAddingFirstContact() {
        PhoneBook phoneBook = new PhoneBook();
        int count = phoneBook.add("Ivan", "123");
        assertEquals(1, count);
    }

    @Test
    public void shouldReturnTwoAfterAddingSecondContact() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Ivan", "123");
        int count = phoneBook.add("Petr", "456");
        assertEquals(2, count);
    }

    @Test
    public void shouldNotAddDuplicateName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Ivan", "123");
        int count = phoneBook.add("Ivan", "789"); // same name — should not add
        assertEquals(1, count);
    }

    @Test
    public void shouldFindNameByNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Ivan", "123");
        String name = phoneBook.findByNumber("123");
        assertEquals("Ivan", name);
    }

    @Test
    public void shouldReturnNullWhenNumberNotFound() {
        PhoneBook phoneBook = new PhoneBook();
        String name = phoneBook.findByNumber("999");
        assertNull(name);
    }

}