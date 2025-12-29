package org.example;

public class RunnableThread implements Runnable{
    public void run() {
        for (int i=0; i<1000; i++){
            System.out.println("Hello from " + Thread.currentThread().getName());
        }
    }
}
