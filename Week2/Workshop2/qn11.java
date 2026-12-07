package Week2.Workshop2;
interface Readable {
    void read();
}
interface Writable {
    void write();
}
class Book implements Readable, Writable {
    @Override
    public void read() {
        System.out.println("I am reading a book.");
    }
    @Override
    public void write() {
        System.out.println("I am writing a book.");
    }
}
public class qn11 {
    public static void main(String[] args) {
        Book b = new Book();
        b.read();
        b.write();
    }
}