package behavioral.itrator.goodCode;

import java.util.*;

public class BookCollection implements Iterable<Book> {

    private Set<Book> books= new TreeSet<>();


    public BookCollection() {

    }

    public void addBook(Book book){
        books.add(book);
    }
    @Override
    public Iterator<Book> iterator() {
        return books.iterator();
    }

}
