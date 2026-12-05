package behavioral.itrator.goodCode;

public class Book implements Comparable<Book> {

    private String title;
    private String content;


    public Book(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                '}';
    }


    @Override
    public int compareTo(Book o) {
        return this.title.compareTo(o.title);
    }
}
