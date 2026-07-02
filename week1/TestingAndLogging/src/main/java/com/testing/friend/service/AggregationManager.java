package com.testing.friend.service;

public class AggregationManager {
    private final DataFetchService fetchService;

    public AggregationManager(DataFetchService fetchService) {
        this.fetchService = fetchService;
    }

    public String getAggregatedData() {
        return fetchService.fetchData();
    }

    public void processAndSave(String data) {
        fetchService.writeData(data);
    }
}
