package com.testing.friend.mockito;

import com.testing.friend.advanced.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MockitoAdvancedFriendTest {

    @Test
    public void testMockDbRepository() {
        DbRepository mockRepo = mock(DbRepository.class);
        when(mockRepo.query()).thenReturn("MockRow");

        DbService service = new DbService(mockRepo);
        assertEquals("Result: MockRow", service.getRecord());
    }

    @Test
    public void testMockWebClient() {
        WebClient mockClient = mock(WebClient.class);
        when(mockClient.get()).thenReturn("XMLData");

        WebService service = new WebService(mockClient);
        assertEquals("Payload: XMLData", service.fetchPayload());
    }

    @Test
    public void testMockStreamIO() {
        StreamReader reader = mock(StreamReader.class);
        StreamWriter writer = mock(StreamWriter.class);

        when(reader.readStream()).thenReturn("Block1");
        doNothing().when(writer).writeStream(anyString());

        StreamService service = new StreamService(reader, writer);
        assertEquals("Streamed: Block1", service.transferStream());

        verify(reader).readStream();
        verify(writer).writeStream("Streamed: Block1");
    }

    @Test
    public void testMockSocketClient() {
        SocketClient client = mock(SocketClient.class);
        when(client.establishConnection()).thenReturn("Connected");

        SocketService service = new SocketService(client);
        assertEquals("Socket: Connected", service.connectSocket());
    }

    @Test
    public void testMultipleReturns() {
        DbRepository mockRepo = mock(DbRepository.class);
        when(mockRepo.query())
                .thenReturn("V1")
                .thenReturn("V2");

        DbService service = new DbService(mockRepo);
        assertEquals("Result: V1", service.getRecord());
        assertEquals("Result: V2", service.getRecord());
    }
}
