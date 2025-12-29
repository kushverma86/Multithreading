package org.example.executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FactorialExecutorServiceExample {

    public int factorial(int n) throws InterruptedException {
        int factorial = 1;
        for(int i=1; i<=n; i++){
            factorial *= i;
        }
        System.out.println("Factorial of " + n + " is " + factorial);
        Thread.sleep(1000);
        return factorial;
    }
    public static void main(String[] args) {
        Thread[] threads = new Thread[9];
        FactorialExecutorServiceExample factorialExecutorServiceExample = new FactorialExecutorServiceExample();
        long startTime  = System.currentTimeMillis();
        ExecutorService executorService = Executors.newFixedThreadPool(9);
        for (int i=1; i<10; i++){

            int finalI1 = i;
            executorService.submit(new Runnable() {
                @Override
                public void run() {
                    int res = 0;
                    try {
                        res = factorialExecutorServiceExample.factorial(finalI1);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(res);
                }
            });

        }

        executorService.shutdown();

        try {
            while (!executorService.awaitTermination(10, TimeUnit.MILLISECONDS)){
                System.out.println("Waiting !!!!!!");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Total Time  :" + (System.currentTimeMillis() - startTime));
    }
}
