import io.aeron.Aeron;
import io.aeron.Publication;
import io.aeron.Subscription;
import io.aeron.driver.MediaDriver;
import io.aeron.logbuffer.FragmentHandler;
import org.agrona.concurrent.UnsafeBuffer;

import java.nio.ByteBuffer;

public class Main {
    public static void main(String[] args) {
        final String aeronChannel = "aeron:ipc";
        final String aeronMessage = "hello";
        final UnsafeBuffer sendBuffer = new UnsafeBuffer(ByteBuffer.allocate(256));
        // steps:
        // 1. use try-with-resources statement: try() {}
        // 2. launch MediaDriver
        try (MediaDriver mediaDriver = MediaDriver.launchEmbedded();
             // 3. connect Aeron client
             Aeron aeron = Aeron.connect(new Aeron.Context()
                     .aeronDirectoryName(mediaDriver.aeronDirectoryName()));
             // 4. use client to initialise Publication
             Subscription sub = aeron.addSubscription(aeronChannel, 10);
             // 5. use client to initialise Subscription
             Publication pub = aeron.addPublication(aeronChannel, 10))
        {
            int msgLength = sendBuffer.putStringAscii(0, aeronMessage);
            long result = pub.offer(sendBuffer, 0, msgLength);
            System.out.println(result);
            System.out.println("Sending: " + aeronMessage);
            FragmentHandler fragmentHandler = (buffer, offset, length, header) -> {
                String receivedMessage = buffer.getStringAscii(offset);
            };
            int times = 0;
            while (times < 1000) {
                int count = sub.poll(fragmentHandler, 10);
                if (count > 0) {
                    System.out.println(count);
                }
                else {
                    times += 1;
                }
            }
        }

    }
}
