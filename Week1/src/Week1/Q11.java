package Week1;

class Book {

    String title = "Muna Madan";
    String author = "Laxmi Prasad Devkota";
    int year = 1995;

    @Override
    public String toString() {
        return "Title: " + title
                + ", Author: " + author
                + ", Year: " + year;
    }
}

public class Q11 {

    public static void main(String[] args) {

        Book B1 = new Book();

        System.out.println(B1);
    }
}