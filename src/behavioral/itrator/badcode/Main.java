package behavioral.itrator.badcode;

import java.util.List;
import java.util.Set;

public class Main {
    static void main() {
        Book book = new Book("java" , "java content");
        Book python = new Book("python" , "python content") ;
        Book cpp = new Book("c++" , "cpp content");
        BookCollection bookCollection = new BookCollection();
        bookCollection.addBook(book);
        bookCollection.addBook(python);
        bookCollection.addBook(cpp);

        Set<Book> books = bookCollection.getBooks();
        for(Book b : books){
            System.out.println(b.toString());
        }
    }
}
