public abstract class Screen {
    protected com.googlecode.lanterna.screen.Screen screen;

    public Screen(com.googlecode.lanterna.screen.Screen screen) {
        this.screen = screen;
    }

    public abstract void show();
}