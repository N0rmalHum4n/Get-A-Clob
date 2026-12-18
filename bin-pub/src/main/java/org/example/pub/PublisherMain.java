package org.example.pub;

import org.example.core.AeronConfig;

public class PublisherMain {

    public static void main(String[] args) {
        System.out.println(AeronConfig.CHANNEL);
        System.out.println(AeronConfig.STREAM_ID);
    }
}
