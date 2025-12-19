package ru.demo.runnablethread;


public class NewThread implements Runnable {

    Thread thread;
    private String threadName;
    private static int threadCount = 0;

    public NewThread() {
        this("Поток-" + (++threadCount));
    }

    public NewThread(String name) {
        this.threadName = name;

        thread = new Thread(this, threadName);
        System.out.println("Создан: " + thread);

        thread.start();
    }

    @Override
    public void run() {
        System.out.println(threadName + " запущен");


        int iterations = 5 + (int)(Math.random() * 6);

        for (int i = iterations; i > 0; i--) {
            System.out.println(threadName + ": " + i);
            try {

                Thread.sleep(500 + (int)(Math.random() * 1000));
            } catch (InterruptedException e) {
                System.out.println(threadName + " прерван");
            }
        }
        System.out.println(threadName + " завершен");
    }

    
    public String getThreadName() {
        return threadName;
    }
}