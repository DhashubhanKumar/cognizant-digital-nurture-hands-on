package com.testing.friend.advanced;

public class DbService {
    private final DbRepository repository;

    public DbService(DbRepository repository) {
        this.repository = repository;
    }

    public String getRecord() {
        return "Result: " + repository.query();
    }
}
