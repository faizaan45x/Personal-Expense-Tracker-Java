package com.expensetracker.thread;

class SharedData {
    private boolean dataReady = false;

    public synchronized void produce() {
        try {
            System.out.println("Producer: Waiting before producing data...");
            Thread.sleep(1000);

            dataReady = true;
            System.out.println("Producer: Data produced.");

            notify();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Producer interrupted.");
        }
    }

    public synchronized void consume() {
        try {
            while (!dataReady) {
                System.out.println("Consumer: Waiting for data...");
                wait();
            }

            System.out.println("Consumer: Data received successfully.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Consumer interrupted.");
        }
    }
}

public class ThreadLabDemo {

    private static int counter = 0;

    private static synchronized void increment() {
        counter++;
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("===== MULTITHREADING LAB =====");

        // Runnable and Thread
        Runnable task = () -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println(
                    Thread.currentThread().getName() + " : " + i
                );
            }
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");

        t1.start();
        t2.start();

        System.out.println("Thread-1 alive: " + t1.isAlive());

        // join()
        t1.join();
        t2.join();

        System.out.println("Both threads completed.");

        // Synchronization
        Runnable counterTask = () -> {
            for (int i = 0; i < 1000; i++) {
                increment();
            }
        };

        Thread t3 = new Thread(counterTask);
        Thread t4 = new Thread(counterTask);

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("Synchronized Counter: " + counter);

        // Inter-thread Communication
        SharedData sharedData = new SharedData();

        Thread consumer = new Thread(sharedData::consume, "Consumer");
        Thread producer = new Thread(sharedData::produce, "Producer");

        consumer.start();
        Thread.sleep(200);
        producer.start();

        consumer.join();
        producer.join();

        System.out.println("===== THREAD DEMO COMPLETED =====");
    }
}