package behavioral.command;

interface Command{
    void execute();
}
class BoldCommand implements Command{
    private TextEditor2 editor2;

    public BoldCommand(TextEditor2 editor2) {
        this.editor2 = editor2;
    }

    @Override
    public void execute() {
        editor2.boldText();
    }
}

class ItalicCommand implements Command{
    private TextEditor2 editor2;

    public ItalicCommand(TextEditor2 editor2) {
        this.editor2 = editor2;
    }

    @Override
    public void execute() {
        editor2.italicText();
    }
}

class Button{
    private Command command;

    public Button(Command command) {
        this.command = command;
    }
    public void click(){
        command.execute();
    }
}

class TextEditor2 {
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

public class WithCommandPattern {

    static void main() {
        TextEditor2 textEditor2 = new TextEditor2();
        Button boldButton = new Button(new BoldCommand(textEditor2));
        Button italicButton = new Button(new ItalicCommand(textEditor2));
        boldButton.click();
        italicButton.click();
    }
}
