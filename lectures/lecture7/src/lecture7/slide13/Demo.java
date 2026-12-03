package lecture7.slide13;

class SharedResource {
    private int value;

    synchronized int updateResource(int[] nums) {
        value = 0;
        for (int num : nums) {
            value += num;
            System.out.println("Проміжне значення в потоці " + Thread.currentThread().getName() + " = " + value);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                System.out.println("Потік перервано.");
            }
        }
        return value;
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();

        Thread a = new Thread(() -> {
            int result = resource.updateResource(new int[]{1, 2, 3, 4});
            System.out.println("Результат потоку A: " + result);
        }, "A");
        Thread b = new Thread(() -> {
            int result = resource.updateResource(new int[]{10, 20, 30});
            System.out.println("Результат потоку B: " + result);
        }, "B");

        a.start();
        b.start();
        a.join();
        b.join();
    }
}
