package lecture7.slide04;

class StudentThread extends Thread {
    public void run() {
        System.out.println("Обробка запиту...");
    }
}

public class Demo {
    public static void main(String[] args) {
        StudentThread thread = new StudentThread();
        thread.start();
    }
}
