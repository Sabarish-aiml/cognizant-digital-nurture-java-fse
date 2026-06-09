import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class VirtualThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        int count = 100000;

        System.out.println("Starting Virtual Threads performance test (" + count + " threads)...");

        Instant startVirtual = Instant.now();
        List<Thread> virtualThreads = new ArrayList<>();
        AtomicInteger virtualCounter = new AtomicInteger(0);

        for (int i = 0; i < count; i++) {
            Thread t = Thread.startVirtualThread(() -> {
                virtualCounter.incrementAndGet();
            });
            virtualThreads.add(t);
        }

        for (Thread t : virtualThreads) {
            t.join();
        }

        Instant endVirtual = Instant.now();
        long durationVirtual = Duration.between(startVirtual, endVirtual).toMillis();
        System.out.println(
                "Virtual Threads: Completed " + virtualCounter.get() + " threads in " + durationVirtual + " ms");

        System.out.println("\nStarting Platform Threads performance test (2,000 threads)...");
        int platformCount = 2000;

        Instant startPlatform = Instant.now();
        List<Thread> platformThreads = new ArrayList<>();
        AtomicInteger platformCounter = new AtomicInteger(0);

        for (int i = 0; i < platformCount; i++) {
            Thread t = Thread.ofPlatform().start(() -> {
                platformCounter.incrementAndGet();
            });
            platformThreads.add(t);
        }

        for (Thread t : platformThreads) {
            t.join();
        }

        Instant endPlatform = Instant.now();
        long durationPlatform = Duration.between(startPlatform, endPlatform).toMillis();
        System.out.println(
                "Platform Threads: Completed " + platformCounter.get() + " threads in " + durationPlatform + " ms");
    }
}
