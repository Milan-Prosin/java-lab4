package lecture7.slide12;

class SyncTask {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class MyThread extends Thread {
    SyncTask task;

    MyThread(SyncTask task) {
        this.task = task;
    }

    public void run() {
        for (int i = 0; i < 1000; i++) {
            task.increment();
        }
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        SyncTask task = new SyncTask();
        MyThread t1 = new MyThread(task);
        MyThread t2 = new MyThread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Значення лічильника: " + task.getCount());
    }
}
