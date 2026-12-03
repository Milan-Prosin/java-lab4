package lecture7.slide14;

class Library {
    private int books;

    Library(int totalBooks) {
        books = totalBooks;
    }

    void borrowBook(String student) {
        synchronized (this) {
            if (books > 0) {
                System.out.println(student + " взяв книгу.");
                books--;
            } else {
                System.out.println("Немає книг для " + student);
            }
        }
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        Library library = new Library(2);
        String[] students = {"Іван", "Олга", "Петро", "Марія"};
        Thread[] threads = new Thread[students.length];

        for (int i = 0; i < students.length; i++) {
            String name = students[i];
            threads[i] = new Thread(() -> library.borrowBook(name));
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
    }
}
