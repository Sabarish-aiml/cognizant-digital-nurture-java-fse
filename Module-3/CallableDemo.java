import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> futures = new ArrayList<>();

        System.out.println("Submitting Callable tasks...");

        for (int i = 1; i <= 5; i++) {
            final int num = i;
            Callable<Integer> task = () -> {
                System.out.println(Thread.currentThread().getName() + " is processing task for number " + num);
                Thread.sleep(100);
                return num * num;
            };
            futures.add(executor.submit(task));
        }

        System.out.println("\nCollecting results using Future.get()...");

        for (int i = 0; i < futures.size(); i++) {
            try {
                int result = futures.get(i).get();
                System.out.println("Task " + (i + 1) + " Result (Square): " + result);
            } catch (InterruptedException | ExecutionException e) {
                System.out.println("Error retrieving result: " + e.getMessage());
            }
        }

        executor.shutdown();
    }
}
