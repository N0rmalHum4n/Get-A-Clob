package org.example.sub;

import io.aeron.Aeron;
import io.aeron.Subscription;
import io.aeron.logbuffer.FragmentHandler;
import io.aeron.logbuffer.Header;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.ShutdownSignalBarrier;
import org.example.core.AeronConfig;

import java.util.concurrent.atomic.AtomicBoolean;

public class SubscriberMain {
    public static void main(String[] args) {
        Aeron.Context subContext = new Aeron.Context();
        final AtomicBoolean running = new AtomicBoolean(true);
        try(ShutdownSignalBarrier subBarrier = new ShutdownSignalBarrier(() -> running.set(false));
            Aeron aeron = Aeron.connect(subContext);
            Subscription subscription = aeron.addSubscription(AeronConfig.CHANNEL, AeronConfig.STREAM_ID);) {
            System.out.println("connected to: " + AeronConfig.CHANNEL + " stream " + AeronConfig.STREAM_ID);
            FragmentHandler subHandler = new ClobFragmentHandler();
            while (running.get()) {
                subscription.poll(subHandler, AeronConfig.FRAGMENT_LIMIT);
            }
        }
    }
}
