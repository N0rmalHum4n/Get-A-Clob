package org.example.driver;

import io.aeron.driver.MediaDriver;
import org.agrona.concurrent.ShutdownSignalBarrier;

import javax.print.attribute.standard.Media;

public class DriverMain {
    public static void main(String[] args) {
        MediaDriver.Context context = new MediaDriver.Context();
        // cannot use final
        // each resource must be instantiated in the brackets
        try(MediaDriver driver = MediaDriver.launch();
            ShutdownSignalBarrier barrier = new ShutdownSignalBarrier();) {
            System.out.println(context.aeronDirectoryName());
            barrier.await();
        }
    }
}
