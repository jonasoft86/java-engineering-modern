package VirtualThreads.LastMile;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadExecutorProvider {

    public static ExecutorService executor() {
        return Executors.newCachedThreadPool();
    }
}