package org.example.executorFramework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

/**
 * Say I have to generate a report and need to perform 3 tasks that contribute to this report
 * how can we do that ??
 */
public class FutureAndCallableExample {

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newFixedThreadPool(3);
        Callable<Integer> task1 = new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                System.out.println("executing task 1");
                return 1;
            }
        };
        Callable<Integer> task2 = new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                System.out.println("executing task 2");
                return 2;
            }
        };

        Callable<Integer> task3 = new Callable<Integer>() {
            @Override
            public Integer call() throws Exception {
                System.out.println("executing task 3");
                return 3;
            }
        };

        List<Callable<Integer>> tasks = Arrays.asList(task1, task2, task3);

        try {
            List<Future<Integer>> results = executorService.invokeAll(tasks);
            int sum = 0;
            for(Future<Integer> f : results){
                sum += f.get();
            }
            System.out.println("Final Report : " + sum);
            executorService.shutdown();

        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }


    }
}
