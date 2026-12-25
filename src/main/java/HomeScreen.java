import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.SGR;

import java.io.IOException;

public class HomeScreen extends Screen {
    private int selectedOption = 0;

    public HomeScreen(com.googlecode.lanterna.screen.Screen screen) {
        super(screen);
    }

    @Override
    public void show() {
        try {
            while (true) {
                screen.clear();
                draw();
                screen.refresh();

                KeyStroke key = screen.readInput();
                if (key != null) {
                    if (key.getKeyType() == KeyType.ArrowUp) {
                        selectedOption = (selectedOption - 1 + 2) % 2;
                    } else if (key.getKeyType() == KeyType.ArrowDown) {
                        selectedOption = (selectedOption + 1) % 2;
                    } else if (key.getKeyType() == KeyType.Enter) {
                        if (selectedOption == 0) {
                            return; // Start Game
                        } else if (selectedOption == 1) {
                            screen.close();
                            System.exit(0);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void draw() {
        String[] options = {"Start Game", "Exit"};
        for (int i = 0; i < options.length; i++) {
            if (i == selectedOption) {
                screen.newTextGraphics().putString(35, 20 + i, options[i], SGR.BOLD, SGR.REVERSE);
            } else {
                screen.newTextGraphics().putString(35, 20 + i, options[i]);
            }
        }
    }
}