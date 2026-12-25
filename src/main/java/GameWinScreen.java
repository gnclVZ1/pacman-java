import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;

public class GameWinScreen extends Screen {

    public GameWinScreen(com.googlecode.lanterna.screen.Screen screen) {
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
        String message = "You Win!";
        TextGraphics graphics = screen.newTextGraphics();
        graphics.putString(35, 20, message, SGR.BOLD, SGR.REVERSE);
    }
}