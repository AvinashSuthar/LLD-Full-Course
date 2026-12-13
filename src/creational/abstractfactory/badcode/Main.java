package creational.abstractfactory.badcode;

class WindowsButton{
    public void render(){
        System.out.println("rendering windows button");
    }
}


class WindowsScrollbar{
    public void scroll(){
        System.out.println("scrolling windows scrollbar");
    }
}


class MacOsButton{
    public void render(){
        System.out.println("rendering MacOs button");
    }
}


class MacOsScrollbar{
    public void scroll(){
        System.out.println("scrolling MacOs scrollbar");
    }
}

public class Main {
    static void main() {

        WindowsButton windowsButton = new WindowsButton();
        WindowsScrollbar windowsScrollbar = new WindowsScrollbar();

        windowsButton.render();
        windowsScrollbar.scroll();

    }
}
