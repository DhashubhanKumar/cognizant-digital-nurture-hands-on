package com.patterns.friend.proxy;

import java.util.HashMap;
import java.util.Map;

public class ProxyQueryExecutor implements QueryExecutor {
    private RealQueryExecutor realExecutor;
    private final Map<String, String> queryCache = new HashMap<>();

    @Override
    public String executeQuery(String sql) {
        // Caching verification
        if (queryCache.containsKey(sql)) {
            System.out.println("Proxy: Returning cached results for query: " + sql);
            return queryCache.get(sql);
        }

        // Lazy Initialization
        if (realExecutor == null) {
            realExecutor = new RealQueryExecutor();
        }

        String result = realExecutor.executeQuery(sql);
        queryCache.put(sql, result);
        return result;
    }
}
