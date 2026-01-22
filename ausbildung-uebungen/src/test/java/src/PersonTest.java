package src;

import org.junit.jupiter.api.Test;

import javax.naming.InvalidNameException;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void setFirstNameTestInvalids() throws InvalidNameException {
    Person p = new Person("Saos","Mustermann");
    assertEquals("Saos" , "!1234!");
    }

    @Test
    void setLastName() throws InvalidNameException {
        Person p = new Person("Saos","Mustermann");
        assertEquals("Mustermann" , "Mustermann!");
    }



    @Test
    void getName() throws ItemNotFoundException, InvalidNameException {
        Person p = new Person("Saos","Mustermann");




    }
}