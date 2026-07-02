package com.testing.friend.spring;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ClientRepositoryTest {

    @Autowired
    private ClientRepository clientRepository;

    @Test
    public void testFindByName() {
        Client c1 = new Client(1L, "Marie");
        Client c2 = new Client(2L, "Gomez");
        clientRepository.save(c1);
        clientRepository.save(c2);

        List<Client> found = clientRepository.findByName("Marie");
        assertEquals(1, found.size());
        assertEquals("Marie", found.get(0).getName());

        List<Client> none = clientRepository.findByName("NonExistent");
        assertTrue(none.isEmpty());
    }
}
