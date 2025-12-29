package org.example;

/**
 * Example of creating a thread by extending
 * Thread class and overriding run method
 */
public class MyThread extends Thread{

    @Override
    public void run() {
        int n = 1000;
        for (int i=0; i<n; i++){
            System.out.println("Hello from " + Thread.currentThread().getName());
        }
    }
}
