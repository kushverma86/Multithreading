package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {

    Lock lock = new ReentrantLock();
    int balance = 500;
    public void outerMethod(){
        lock.lock();
        try {
            System.out.println("Inside outer method acquired via " + Thread.currentThread().getName());
            innerMethod();
        }catch (Exception e){

        }
        finally {
            lock.unlock();
        }
    }

    private void innerMethod() {
        lock.lock();
        try{
            System.out.println("Try inner method Thread " + Thread.currentThread().getName());
            Thread.sleep(10000);

        }catch (Exception e){

        }finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        ReentrantLockExample  reentrantLockExample = new ReentrantLockExample();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                reentrantLockExample.outerMethod();
            }
        };

        Thread taskt1 = new Thread(runnable, "Thread-1");
        Thread task2 = new Thread(runnable, "Thread-2");

        taskt1.start();
        task2.start();

        taskt1.join();
        task2.join();

        System.out.println("Code completed");
    }
}
