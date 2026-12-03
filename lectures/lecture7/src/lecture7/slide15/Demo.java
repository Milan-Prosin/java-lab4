package lecture7.slide15;

class Printer {
    private boolean isBusy = false;

    synchronized void printDocument(String docName) {
        while (isBusy) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Очікування перервано");
            }
        }
        isBusy = true;
        System.out.println("Друк документу: " + docName);
        isBusy = false;
        notifyAll();
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        Printer printer = new Printer();
        Thread t1 = new Thread(() -> printer.printDocument("Звіт.pdf"));
        Thread t2 = new Thread(() -> printer.printDocument("Лекція.docx"));
        Thread t3 = new Thread(() -> printer.printDocument("Фото.png"));

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
        System.out.println("Усі документи надруковано");
    }
}
