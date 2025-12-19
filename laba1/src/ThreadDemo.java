package ru.demo.runnablethread;


public class ThreadDemo {
    public static void main(String[] args) {
        System.out.println("Главный поток запущен");


        ru.demo.runnablethread.NewThread[] threads = new ru.demo.runnablethread.NewThread[10];
        for (int i = 0; i < 10; i++) {
            threads[i] = new ru.demo.runnablethread.NewThread("Поток-" + (i + 1));
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Создание потоков прервано");
            }
        }


        for (int i = 100; i > 90; i--) {
            System.out.println("Главный поток: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Главный поток прерван");
            }
        }


        try {
            for (ru.demo.runnablethread.NewThread thread : threads) {
                thread.thread.join();
            }
        } catch (InterruptedException e) {
            System.out.println("Ожидание потоков прервано");
        }

        System.out.println("Главный поток завершен");
    }
}