package org.example;


import com.sun.org.apache.xml.internal.security.signature.reference.ReferenceNodeSetData;

public class ProducerConsumerExample {

    int value;
    boolean hasData;

    public synchronized void  produceData(int val){
        while (hasData){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        this.value = val;
        this.hasData = true;
        System.out.println(Thread.currentThread().getName() + "has produced data " + val);
        notify();
    }


    public  synchronized int consume(){
        while (!hasData){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(Thread.currentThread().getName() + "has consumed data " + value);
        hasData = false;
        notify();
        return this.value;
    }

    public static void main(String[] args) {

        ProducerConsumerExample producerConsumerExample = new ProducerConsumerExample();
        Thread t1 = new Thread(() -> {
            for (int i=0; i<10; i++){
                producerConsumerExample.produceData(i);
            }
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            for (int i=0; i<10; i++){
                producerConsumerExample.consume();
            }
        }, "Thread-2");

        t1.start();
        t2.start();





    }
}
