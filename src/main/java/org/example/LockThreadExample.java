package org.example;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockThreadExample {

    int accountbalance = 500;
    Lock lock = new ReentrantLock();

    public void withdraw(int amount){

        System.out.println("Attempting to Withdraw Balance via " + Thread.currentThread().getName());
        try{
            if (lock.tryLock(5, TimeUnit.SECONDS)){
                if (accountbalance - amount >= 0){
                    try {
                        Thread.sleep(10000);
                        System.out.println("Withdrawing balance via : " + Thread.currentThread().getName());
                        accountbalance = accountbalance - amount;
                        System.out.println("Balance withdrawn current balance : " + accountbalance);
                    }catch (Exception e){

                    }finally {
                        lock.unlock();
                    }
                }
                else {
                    System.out.println(" Can't withdraw");
                }
            }
            else {
                System.out.println(Thread.currentThread().getName() + " cant acquire the lock");
            }
        }catch (Exception e){
            System.out.println("Exception raised");
        }

    }


    public static void main(String[] args) throws InterruptedException {
        LockThreadExample lockThreadExample = new LockThreadExample();

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                lockThreadExample.withdraw(50);
            }
        };

        Thread task1 = new Thread(runnable, "Thread 1");
        Thread task2 = new Thread(runnable, "Thread-2");
//        Thread task3 = new Thread(runnable, "Thread 3");
//        Thread task4 = new Thread(runnable, "Thread-4");
//        Thread task5 = new Thread(runnable, "Thread 5");
//        Thread task6 = new Thread(runnable, "Thread-6");
//        Thread task7 = new Thread(runnable, "Thread 7");
//        Thread task8 = new Thread(runnable, "Thread-8");

        task1.start();
        task2.start();
//        task3.start();
//        task4.start();
//        task5.start();
//        task6.start();
//        task7.start();
//        task8.start();

        task1.join();
        task2.join();
//        task3.join();
//        task4.join();

        System.out.println("Final balance : " + lockThreadExample.accountbalance);
    }
}
