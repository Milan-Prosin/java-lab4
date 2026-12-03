package lecture7.slide06;

class MyTask implements Runnable {
    public void run() {
        System.out.println("Задача виконується в потоці " + Thread.currentThread().getName());
    }
}

class MyThread {
    Thread thrd;

    MyThread(String name) {
        thrd = new Thread(new MyTask(), name);
    }

    public static MyThread createAndStart(String name) {
        MyThread myThrd = new MyThread(name);
        myThrd.thrd.start();
        return myThrd;
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new MyTask(), "StudentThread");
        thread.start();
        System.out.println("Ім'я потоку: " + thread.getName());
        thread.join();

        MyThread mt = MyThread.createAndStart("StudentThread2");
        mt.thrd.join();
    }
}
