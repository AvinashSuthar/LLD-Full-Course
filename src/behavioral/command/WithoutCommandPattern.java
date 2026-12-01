package behavioral.command;

class TextEditor{
    public void boldText(){
        System.out.println("Bold text");
    }

    public void italicText(){
        System.out.println("Italic text");
    }
    public void underlineText(){
        System.out.println("Underline text");
    }
}

class BoldButton{
    TextEditor textEditor;
    public BoldButton(TextEditor textEditor){
        this.textEditor = textEditor;
    }
    public void click(){
        textEditor.boldText();
    }
}

class ItalicButton{
    TextEditor textEditor;
    public ItalicButton(TextEditor textEditor){
        this.textEditor = textEditor;
    }
    public void click(){
        textEditor.italicText();
    }
}


public class WithoutCommandPattern {
    static void main() {
        TextEditor textEditor = new TextEditor();
        BoldButton boldButton = new BoldButton(textEditor);
        ItalicButton italicButton  = new ItalicButton(textEditor);
        boldButton.click();
        italicButton.click();
    }
}
