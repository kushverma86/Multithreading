package org.example;

import java.util.concurrent.atomic.AtomicInteger;

public class ThreadRaceCondition {

//    private int count = 0;
    private final AtomicInteger count = new AtomicInteger(0);

    public void  increment(){
//        this.count++;
        this.count.incrementAndGet();
    }

//    public synchronized void incSyncronized(){
//        this.count++;
//    }
//
//    public void incSyncronizedBlock(){
//        synchronized (this){
//            this.count++;
//        }
//    }



    public AtomicInteger getCount() {
        return this.count;
    }


    public static void main(String[] args) throws InterruptedException {
        ThreadRaceCondition trc = new ThreadRaceCondition();
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i=0; i<10000; i++){
                    trc.increment();
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i=0; i<10000; i++){
                    trc.increment();
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Total count " + trc.getCount());
    }
}
