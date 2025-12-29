package org.example.executorFramework;

public class FactorialExampleThread {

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
        FactorialExampleThread factorialExampleThread = new FactorialExampleThread();
        System.out.println("Start time : " + System.currentTimeMillis());
        for (int i=1; i<10; i++){
            int finalI = i;
            threads[i-1] = new Thread(() -> {
                try {
                    int res = factorialExampleThread.factorial(finalI);
                    System.out.println(res);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });

            threads[i-1].start();
        }

        for (int i=1; i<10; i++){
            try {
                threads[i-1].join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("End time :" + System.currentTimeMillis());
    }
}
