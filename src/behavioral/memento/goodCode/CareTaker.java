package behavioral.memento.goodCode;

import java.util.Stack;

public class CareTaker {
    private final Stack<EditorMemento> editorMementos;

    public CareTaker() {
        this.editorMementos = new Stack<>();
    }

    public void saveState(TextEditor textEditor) {
        editorMementos.push(textEditor.save());
    }

    public void undo(TextEditor textEditor){
        if(!editorMementos.isEmpty()){
            editorMementos.pop();
            textEditor.restore(editorMementos.peek());
        }
    }




}
