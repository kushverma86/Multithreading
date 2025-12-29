package org.example;


class Pen{

    public synchronized void writeWithPenAndPaper(Paper paper){
        System.out.println(Thread.currentThread().getName() + " is using Pen " +this +  " trying to acquire Paper " + paper  );
        paper.finishWriting();
    }


    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + " finished writing using Pen " + this);
    }
}


class Paper{

    public synchronized void writeWithPenAndPaper(Pen pen){
        System.out.println(Thread.currentThread().getName() + " is using Paper " +this +  " trying to acquire Pen " + pen  );
        pen.finishWriting();
    }


    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + " finished writing using Paper " + this);
    }
}

class Task1 implements Runnable{

    Pen pen;
    Paper paper;

    Task1(Pen pen, Paper paper){
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        pen.writeWithPenAndPaper(paper);
    }
}


class Task2 implements Runnable{

    Pen pen;
    Paper paper;

    Task2(Pen pen, Paper paper){
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        synchronized (pen){
            paper.writeWithPenAndPaper(pen);
        }
    }
}
public class DeadLockExample {
    public static void main(String[] args) throws InterruptedException {
        Pen pen = new Pen();
        Paper paper = new Paper();
        Thread thread1 = new Thread(new Task1(pen, paper), "Thread-1");
        Thread thread2 = new Thread(new Task2(pen, paper), "Thread-2");

        thread1.start();
        thread2.start();

//        thread1.join();
//        thread2.join();

    }


}
