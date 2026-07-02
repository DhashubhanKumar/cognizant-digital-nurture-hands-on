package com.testing.friend.spring;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.NoSuchElementException;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClientController.class)
public class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClientService clientService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetClient_Success() throws Exception {
        Client client = new Client(1L, "Skyler");
        when(clientService.getClientById(1L)).thenReturn(client);

        mockMvc.perform(get("/clients/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Skyler"));

        verify(clientService).getClientById(1L);
    }

    @Test
    public void testGetClient_NotFound_MappedByAdvice() throws Exception {
        when(clientService.getClientById(99L)).thenThrow(new NoSuchElementException("Client not found"));

        mockMvc.perform(get("/clients/99"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Client not found"));

        verify(clientService).getClientById(99L);
    }

    @Test
    public void testCreateClient_Success() throws Exception {
        Client client = new Client(2L, "Flynn");
        when(clientService.saveClient(any(Client.class))).thenReturn(client);

        mockMvc.perform(post("/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(client)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("Flynn"));

        verify(clientService).saveClient(any(Client.class));
    }
}
