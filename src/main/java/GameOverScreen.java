import com.googlecode.lanterna.SGR;

public class GameOverScreen extends Screen {

    public GameOverScreen(com.googlecode.lanterna.screen.Screen screen) {
        super(screen);
    }

    @Override
    public void show() {
        try {
            screen.clear();
            draw();
            screen.refresh();
            Thread.sleep(5000); // Wait for 5 seconds
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void draw() {
        String message = "Game Over";
        screen.newTextGraphics().putString(35, 20, message, SGR.BOLD, SGR.REVERSE);
    }
}