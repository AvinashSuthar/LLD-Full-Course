package behavioral.itrator.badcode;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class BookCollection {
    private Set<Book> books = new TreeSet<>();

    public BookCollection() {

    }

    public void addBook(Book book){
        books.add(book);
    }
    public Set<Book> getBooks(){
        return  this.books;
    }


}
