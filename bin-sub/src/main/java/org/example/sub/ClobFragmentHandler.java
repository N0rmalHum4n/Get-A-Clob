package org.example.sub;

import io.aeron.logbuffer.FragmentHandler;
import io.aeron.logbuffer.Header;
import org.agrona.DirectBuffer;

public class ClobFragmentHandler implements FragmentHandler {
    @Override
    public void onFragment(DirectBuffer buffer, int offset, int length, Header header) {
        final String msg = buffer.getStringAscii(offset);
        System.out.println("Received: " + msg);
    }
}

