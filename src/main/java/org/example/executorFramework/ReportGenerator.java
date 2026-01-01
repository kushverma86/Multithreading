package org.example.executorFramework;

import java.util.List;
import java.util.concurrent.*;

public class ReportGenerator {

    ExecutorService threadPool = Executors.newFixedThreadPool(3);

    class Task implements Callable<Integer>{

        @Override
        public Integer call() throws Exception {
            return 1;
        }
    }

    class Report{
        int n;
    }

    Report generateReport(List<Task> tasks) throws InterruptedException {

        List<Future<Integer>> tasksResult = threadPool.invokeAll(tasks);

        try {
            return buildReport(tasksResult);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }


    }

    private Report buildReport(List<Future<Integer>> tasksResult) throws ExecutionException, InterruptedException {
        Report report = new Report();
        for (Future<Integer> taskresult : tasksResult){
            report.n += taskresult.get();
        }

        return report;
    }
}
