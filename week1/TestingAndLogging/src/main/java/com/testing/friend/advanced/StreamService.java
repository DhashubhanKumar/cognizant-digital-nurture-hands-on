package com.testing.friend.advanced;

public class StreamService {
    private final StreamReader reader;
    private final StreamWriter writer;

    public StreamService(StreamReader reader, StreamWriter writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public String transferStream() {
        String data = reader.readStream();
        String processed = "Streamed: " + data;
        writer.writeStream(processed);
        return processed;
    }
}
