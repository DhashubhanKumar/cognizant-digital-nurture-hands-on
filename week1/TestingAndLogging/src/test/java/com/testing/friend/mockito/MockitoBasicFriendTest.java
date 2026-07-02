package com.testing.friend.mockito;

import com.testing.friend.service.DataFetchService;
import com.testing.friend.service.AggregationManager;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MockitoBasicFriendTest {

    @Test
    public void testMockAndStub() {
        DataFetchService fetchService = mock(DataFetchService.class);
        when(fetchService.fetchData()).thenReturn("Standard Data");

        AggregationManager manager = new AggregationManager(fetchService);
        assertEquals("Standard Data", manager.getAggregatedData());
    }

    @Test
    public void testInteractionAndOrder() {
        DataFetchService fetchService = mock(DataFetchService.class);
        AggregationManager manager = new AggregationManager(fetchService);

        manager.getAggregatedData();
        manager.processAndSave("BackupData");

        verify(fetchService).fetchData();
        verify(fetchService).writeData("BackupData");

        InOrder order = inOrder(fetchService);
        order.verify(fetchService).fetchData();
        order.verify(fetchService).writeData("BackupData");
    }

    @Test
    public void testVoidMethodException() {
        DataFetchService fetchService = mock(DataFetchService.class);
        doThrow(new RuntimeException("Write Blocked")).when(fetchService).writeData("fail");

        AggregationManager manager = new AggregationManager(fetchService);
        
        assertThrows(RuntimeException.class, () -> {
            manager.processAndSave("fail");
        });
    }

    @Test
    public void testMultipleReturns() {
        DataFetchService fetchService = mock(DataFetchService.class);
        when(fetchService.fetchData())
                .thenReturn("Val1")
                .thenReturn("Val2");

        AggregationManager manager = new AggregationManager(fetchService);
        assertEquals("Val1", manager.getAggregatedData());
        assertEquals("Val2", manager.getAggregatedData());
    }
}
