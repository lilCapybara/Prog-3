package TP7;

public class ThreadImplementa implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(i + " " + Thread.currentThread().getName());
            System.out.println("Termina thread " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) {
        new Thread(new ThreadImplementa(), "Thread 1").start();
        new Thread(new ThreadImplementa(), "Thread 2").start();
        System.out.println("Termina thread");
    }
}
