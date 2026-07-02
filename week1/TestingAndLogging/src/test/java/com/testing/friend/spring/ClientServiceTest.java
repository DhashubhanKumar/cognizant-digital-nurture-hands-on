package com.testing.friend.spring;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientService clientService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetClientById_Success() {
        Client client = new Client(1L, "Jesse");
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        Client fetched = clientService.getClientById(1L);
        assertNotNull(fetched);
        assertEquals("Jesse", fetched.getName());
        verify(clientRepository).findById(1L);
    }

    @Test
    public void testGetClientById_NotFound() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> {
            clientService.getClientById(99L);
        });

        verify(clientRepository).findById(99L);
    }
}
