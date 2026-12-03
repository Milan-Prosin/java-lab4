package lecture7.slide05;

class Task implements Runnable {
    public void run() {
        System.out.println("Запуск нового потоку");
    }
}

public class Demo {
    public static void main(String[] args) {
        Thread thread = new Thread(new Task());
        thread.start();
    }
}
