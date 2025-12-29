package org.example;

public class ThreadStateObserver {


    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new Runnable() {
            public void run() {
                System.out.println(Thread.currentThread().getName());
                for (int i=0; i<100; i++){
                    System.out.println("Hello from " + Thread.currentThread().getName());

                }

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                for (int i=0; i<100; i++){
                    System.out.println("Hello from " + Thread.currentThread().getName() + " after sleep");
                }


            }
        });

        System.out.println(t1.getState());

        t1.start();



        int i=0;

        while(i<10){
            System.out.println(t1.getState());
            i++;
        }

//        Thread.sleep(100);
        t1.wait(100);

        while(i<20){
            System.out.println(t1.getState());
            i++;
        }

        t1.notify();



        t1.join();
        System.out.println(t1.getState());


        System.out.println("Finish");



    }
}
