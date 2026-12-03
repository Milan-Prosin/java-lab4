package lecture7.slide09;

class MyThread implements Runnable {
    Thread thrd;

    MyThread(String name) {
        thrd = new Thread(this, name);
    }

    public static MyThread createAndStart(String name) {
        MyThread myThread = new MyThread(name);
        myThread.thrd.start();
        return myThread;
    }

    @Override
    public void run() {
        System.out.println(thrd.getName() + " запущено.");
        try {
            for (int count = 0; count < 10; count++) {
                Thread.sleep(400);
                System.out.println(thrd.getName() + ": count = " + count);
            }
        } catch (InterruptedException exc) {
            System.out.println(thrd.getName() + " перервано.");
        }
        System.out.println(thrd.getName() + " завершено.");
    }
}

public class CheckThreadStatus {
    public static void main(String[] args) {
        MyThread mt1 = MyThread.createAndStart("Task #1");
        MyThread mt2 = MyThread.createAndStart("Task #2");
        MyThread mt3 = MyThread.createAndStart("Task #3");

        do {
            System.out.print(".");
            try {
                Thread.sleep(100);
            } catch (InterruptedException exc) {
                System.out.println("Головний потік перервний.");
            }
        } while (mt1.thrd.isAlive() || mt2.thrd.isAlive() || mt3.thrd.isAlive());

        System.out.println("Головний потік завершений.");
    }
}
