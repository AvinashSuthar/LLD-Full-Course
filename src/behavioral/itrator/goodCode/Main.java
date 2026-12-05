package behavioral.itrator.goodCode;


import java.util.Iterator;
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
        Iterator<Book> bookIterator = bookCollection.iterator();
        while(bookIterator.hasNext()){
            System.out.println(bookIterator.next().toString());
        }
    }
}
