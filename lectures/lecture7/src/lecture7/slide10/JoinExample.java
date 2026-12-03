package lecture7.slide10;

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

public class JoinExample {
    public static void main(String[] args) {
        MyThread mt1 = MyThread.createAndStart("Task #1");
        MyThread mt2 = MyThread.createAndStart("Task #2");
        MyThread mt3 = MyThread.createAndStart("Task #3");

        try {
            mt1.thrd.join();
            System.out.println("Task #1 приєднано.");
            mt2.thrd.join();
            System.out.println("Task #2 приєднано.");
            mt3.thrd.join();
            System.out.println("Task #3 приєднано.");
        } catch (InterruptedException e) {
            System.out.println("Головний потік перервний.");
        }

        System.out.println("Головний потік завершений.");
    }
}
