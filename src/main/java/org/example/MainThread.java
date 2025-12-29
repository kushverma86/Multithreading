package org.example;

public class MainThread {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello");
        System.out.println(Thread.currentThread().getName());
        Thread myThread = new MyThread();
        myThread.start();
        for (int i=0; i<1000; i++){
            System.out.println("hello from " + Thread.currentThread().getName());
//            Thread.sleep(100);
        }

        Thread t1 = new Thread(new RunnableThread());
        t1.start();
    }

    void test(){
        System.out.println(Thread.currentThread().getName());
    }


}
