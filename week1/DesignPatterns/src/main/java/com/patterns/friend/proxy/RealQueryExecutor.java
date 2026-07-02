package com.patterns.friend.proxy;

public class RealQueryExecutor implements QueryExecutor {

    public RealQueryExecutor() {
        establishDbConnection();
    }

    private void establishDbConnection() {
        System.out.println("Database: Establishing physical connection to secure server...");
        try {
            // Simulate connection delay
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Database: Connection established successfully.");
    }

    @Override
    public String executeQuery(String sql) {
        System.out.println("Database: Querying server -> " + sql);
        return "ResultSet for [" + sql + "]";
    }
}
