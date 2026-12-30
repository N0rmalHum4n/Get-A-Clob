package org.example.core;

public final class AeronConfig {
    public static final String CHANNEL = "aeron:ipc";
    public static final int STREAM_ID = 1001;
    public static final int FRAGMENT_LIMIT = 10;

    private AeronConfig() {

    }
}
