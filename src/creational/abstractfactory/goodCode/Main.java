package creational.abstractfactory.goodCode;


interface Button{
    void render();
}
interface Scrollbar{
    void scroll();
}

class WindowsButton implements Button{

    @Override
    public void render() {
        System.out.println("rendering windows button");
    }
}
class WindowsScrollbar implements Scrollbar{

    @Override
    public void scroll() {
        System.out.println("scrolling windows scrollbar");

    }
}

class MacOSButton implements Button{

    @Override
    public void render() {
        System.out.println("rendering macos button");
    }
}
class MacOSScrollbar implements Scrollbar{

    @Override
    public void scroll() {
        System.out.println("scrolling macos scrollbar");

    }
}

interface UIFactory{
    Button createButton();
    Scrollbar createScrollbar();
}

class WindowsFactory implements UIFactory{

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Scrollbar createScrollbar() {
        return new WindowsScrollbar();
    }
}
class MacOSFactory implements UIFactory{

    @Override
    public Button createButton() {
        return new MacOSButton();
    }

    @Override
    public Scrollbar createScrollbar() {
        return new MacOSScrollbar();
    }
}



public class Main {

    private Button button;
    private Scrollbar scrollbar;
    public Main(UIFactory uiFactory) {
        this.button = uiFactory.createButton();
        this.scrollbar = uiFactory.createScrollbar();
    }

    static void main() {

        UIFactory windowsFactory = new WindowsFactory();

        Main app = new Main(new MacOSFactory());
        app.scrollbar.scroll();
        app.button.render();

    }

}
