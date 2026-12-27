package com.dakshabhi.day7;

class TaskOne extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Task 1: " + i);
        }
    }
}

class TaskTwo extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Task 2: " + i);
        }
    }
}

public class TwoThreads {
    public static void main(String[] args) {

        TaskOne t1 = new TaskOne();
        TaskTwo t2 = new TaskTwo();

        t1.start();
        t2.start();
    }
}