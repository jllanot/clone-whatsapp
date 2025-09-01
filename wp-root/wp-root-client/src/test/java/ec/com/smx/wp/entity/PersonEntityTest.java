package ec.com.smx.wp.entity;

import org.junit.jupiter.api.Test;
import  org.junit.jupiter.api.Assertions;

public class PersonEntityTest {

    @Test
    public void testGetId() {
        PersonEntity personEntity = PersonEntity.builder()
            .documentNumber("1752387504")
            .email("test@krugercorp.ec")
            .firstName("faker.name().firstName()")
            .lastName("faker.name().lastName()")
            .build();
        Assertions.assertEquals(personEntity.getPersonId(), personEntity.getId());
    }
}
