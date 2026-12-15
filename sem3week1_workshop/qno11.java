
package sem3week1_workshop;

public class qno11 {

    // Book class
    static class Book {

        String title;
        String author;
        int year;

        // Constructor
        Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        // Override toString method
        @Override
        public String toString() {

            return "Book Title: " + title +
                   ", Author: " + author +
                   ", Year: " + year;
        }
    }

    // Main method
    public static void main(String[] args) {

        Book book1 = new Book("Java Programming", "James Gosling", 1995);

        System.out.println(book1);
    }
}
