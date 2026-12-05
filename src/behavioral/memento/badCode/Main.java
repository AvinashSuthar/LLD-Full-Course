package behavioral.memento.badCode;

class TextEditor{
    private String text;

    public TextEditor(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}


public class Main {

    static void main() {

        TextEditor textEditor = new TextEditor("hello");
        System.out.println(textEditor.getText());
        textEditor.setText("new text");
        System.out.println(textEditor.getText());

    }
}
