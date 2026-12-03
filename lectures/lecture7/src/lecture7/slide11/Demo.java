package lecture7.slide11;

class Priority implements Runnable {
    int count = 0;
    Thread thrd;
    static volatile boolean stop = false;

    Priority(String name) {
        thrd = new Thread(this, name);
    }

    public void run() {
        System.out.println("Потік " + thrd.getName() + " запущено");
        long end = System.currentTimeMillis() + 2000;
        while (!stop && System.currentTimeMillis() < end) {
            count++;
        }
        stop = true;
        System.out.println("Потік " + thrd.getName() + " завершено");
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        Priority mt1 = new Priority("Високий пріоритет");
        Priority mt2 = new Priority("Низький пріоритет");

        mt1.thrd.setPriority(Thread.NORM_PRIORITY + 2);
        mt2.thrd.setPriority(Thread.NORM_PRIORITY - 2);

        System.out.println("Пріоритет 1: " + mt1.thrd.getPriority());
        System.out.println("Пріоритет 2: " + mt2.thrd.getPriority());

        mt1.thrd.start();
        mt2.thrd.start();

        mt1.thrd.join();
        mt2.thrd.join();

        System.out.println("Лічильник потоку з високим пріоритетом: " + mt1.count);
        System.out.println("Лічильник потоку з низьким пріоритетом: " + mt2.count);
    }
}
