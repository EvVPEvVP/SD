Гонка:
counter++ выглядит как одна операция: прочитать значение, прибавить 1, записать обратно. 
Два потока могут прочитать одно и то же число и оба записать +1. 
Одно увеличение теряется, поэтому вместо 1000000 часто получается меньше.

Deadlock.
Первый поток взял lock1 и ждёт lock2. Второй взял lock2 и ждёт lock1. Каждый ждёт другого и оба зависли.



import java.util.concurrent.atomic.AtomicInteger;

public class RaceConditionFixed {
    private static final AtomicInteger counter = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        int numberOfThreads = 10;
        Thread[] threads = new Thread[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100000; j++) {
                    counter.incrementAndGet();
                }
            });
            threads[i].start();
        }

        for (int i = 0; i < numberOfThreads; i++) {
            threads[i].join();
        }

        System.out.println("Final counter value: " + counter.get());
    }
}


public class DeadlockFixed {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            synchronized (lock1) {
                System.out.println(Thread.currentThread().getName() + " acquired lock1");
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                synchronized (lock2) {
                    System.out.println(Thread.currentThread().getName() + " acquired lock2");
                }
            }
        };

        Thread thread1 = new Thread(task, "Thread 1");
        Thread thread2 = new Thread(task, "Thread 2");

        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        System.out.println("Finished");
    }
}
