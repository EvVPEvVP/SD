//1. synchronized: реализация кассы с одним окном

public class TicketOffice {
    private int nextTicket = 1;

    public synchronized int buyTicket(String name) {
        int ticket = nextTicket;
        nextTicket++;
        System.out.println(name + " получил билет " + ticket);
        return ticket;
    }

    public static void main(String[] args) throws InterruptedException {
        TicketOffice office = new TicketOffice();
        Thread t1 = new Thread(() -> office.buyTicket("Анна"));
        Thread t2 = new Thread(() -> office.buyTicket("Борис"));
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }
}

//2. Semaphore: парковка на 2 места
import java.util.concurrent.Semaphore;

public class Parking {
    private final Semaphore places = new Semaphore(2);

    public void park(String car) {
        try {
            places.acquire();
            System.out.println(car + " на парковке");
            Thread.sleep(500);
            System.out.println(car + " уехал");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            places.release();
        }
    }

    public static void main(String[] args) {
        Parking parking = new Parking();
        for (int i = 1; i <= 4; i++) {
            String car = "Машина " + i;
            new Thread(() -> parking.park(car)).start();
        }
    }
}

//3. ReentrantReadWriteLock: прайс все читают, а меняет один
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class PriceList {
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private int price = 100;

    public int getPrice() {
        lock.readLock().lock();
        try {
            return price;
        } finally {
            lock.readLock().unlock();
        }
    }

    public void setPrice(int newPrice) {
        lock.writeLock().lock();
        try {
            price = newPrice;
            System.out.println("Новая цена: " + price);
        } finally {
            lock.writeLock().unlock();
        }
    }

    public static void main(String[] args) {
        PriceList list = new PriceList();
        new Thread(() -> System.out.println("Читаю: " + list.getPrice())).start();
        new Thread(() -> list.setPrice(150)).start();
        new Thread(() -> System.out.println("Читаю: " + list.getPrice())).start();
    }
}

//4. CyclicBarrier: 3е игроков, игра стартует когда все готовы
import java.util.concurrent.CyclicBarrier;

public class GameStart {
    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3, () ->
                System.out.println("Все готовы, старт!"));

        Runnable player = () -> {
            try {
                System.out.println(Thread.currentThread().getName() + " загрузился");
                barrier.await();
                System.out.println(Thread.currentThread().getName() + " играет");
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        new Thread(player, "Игрок 1").start();
        new Thread(player, "Игрок 2").start();
        new Thread(player, "Игрок 3").start();
    }
}

//5. AtomicInteger: счётчик лайков
import java.util.concurrent.atomic.AtomicInteger;

public class LikeCounter {
    private final AtomicInteger likes = new AtomicInteger(0);

    public void like() {
        likes.incrementAndGet();
    }

    public int getLikes() {
        return likes.get();
    }

    public static void main(String[] args) throws InterruptedException {
        LikeCounter counter = new LikeCounter();
        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter.like();
                }
            });
            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            threads[i].join();
        }

        System.out.println("Лайков: " + counter.getLikes());
    }
}
