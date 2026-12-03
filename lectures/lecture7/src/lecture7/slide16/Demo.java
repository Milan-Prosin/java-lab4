package lecture7.slide16;

class MyThread implements Runnable {
    Thread thrd;
    private boolean suspended = false;
    private boolean stopped = false;

    MyThread(String name) {
        thrd = new Thread(this, name);
    }

    public synchronized void mysuspend() {
        suspended = true;
    }

    public synchronized void myresume() {
        suspended = false;
        notify();
    }

    public synchronized void mystop() {
        stopped = true;
        notify();
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i < 100; i++) {
                synchronized (this) {
                    while (suspended) {
                        wait();
                    }
                    if (stopped) break;
                }
                System.out.print(i + " ");
                Thread.sleep(250);
            }
        } catch (InterruptedException e) {
            System.out.println("Потік перервано");
        }
        System.out.println();
        System.out.println("Потік " + thrd.getName() + " завершено");
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        MyThread ob = new MyThread("Мій потік");
        ob.thrd.start();

        Thread.sleep(1000);
        ob.mysuspend();
        System.out.println();
        System.out.println("Потік призупинено");

        Thread.sleep(1000);
        ob.myresume();
        System.out.println("Потік відновлено");

        Thread.sleep(1000);
        ob.mystop();
        ob.thrd.join();
    }
}
