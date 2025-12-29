package org.example.executorFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class SceduleExecutorClass {

    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService  scheduler = Executors.newScheduledThreadPool(2);

        scheduler.scheduleAtFixedRate(new Runnable() {
            @Override
            public void run() {
                System.out.println("hello");
            }
        }, 0, 1000, TimeUnit.MILLISECONDS);

        scheduler.schedule(() -> {
            System.out.println("Initiating ShutDown.....");
            scheduler.shutdown();
        }, 5, TimeUnit.SECONDS);



    }
}
