package behavioral.memento.goodCode;

public class TextEditor {
    private String content;

    public TextEditor(String content) {
        this.content = content;
    }

    public EditorMemento save(){
        return  new EditorMemento(content);
    }


    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void restore(EditorMemento memento) {
        this.content = memento.getContent();

    }
}
