package Week1.Workshop1;

public class qn11 {

    String title;
    String author;
    int year;

    @Override
    public String toString() {
        return "Book Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }
    public static void main(String[] args) {
        qn11 b1 = new qn11();
        b1.title = "Java";
        b1.author = "Saurabh Yadav";
        b1.year = 2026;
        System.out.println(b1);
    }
}
