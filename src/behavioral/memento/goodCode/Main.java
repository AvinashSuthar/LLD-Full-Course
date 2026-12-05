package behavioral.memento.goodCode;

public class Main {
    static void main() {
        TextEditor textEditor = new TextEditor("hello");
        CareTaker careTaker = new CareTaker(); // save the history
                careTaker.saveState(textEditor);
                textEditor.setContent("hello everyone");
        careTaker.saveState(textEditor);
        textEditor.setContent("hello everyone asdfasdf");
        careTaker.saveState(textEditor);


        System.out.println(textEditor.getContent());
    }
}
