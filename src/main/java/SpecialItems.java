import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class SpecialItems extends Items {

    private final String type;

    public SpecialItems(int x, int y, String type) {
        super(x, y);
        this.type = type;
    }

    @Override
    public void draw(TextGraphics graphics) {
        switch (type) {
            case "PowerPellet":
                graphics.setForegroundColor(TextColor.Factory.fromString("#FFFF00"));
                graphics.setCharacter(getPosition().getX(), getPosition().getY(), TextCharacter.fromCharacter('O')[0]);
                break;
            case "ExtraLife":
                graphics.setForegroundColor(TextColor.Factory.fromString("#00FF00"));
                graphics.setCharacter(getPosition().getX(), getPosition().getY(), TextCharacter.fromCharacter('+')[0]);
                break;
            case "SpeedBoost":
                graphics.setForegroundColor(TextColor.Factory.fromString("#FF00FF"));
                graphics.setCharacter(getPosition().getX(), getPosition().getY(), TextCharacter.fromCharacter('*')[0]);
                break;
            default:
                graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
                graphics.setCharacter(getPosition().getX(), getPosition().getY(), TextCharacter.fromCharacter('?')[0]);
                break;
        }
    }

    public String getType() {
        return this.type;
    }

    public void applyEffect(Pacman pacman) {
        switch (type) {
            case "PowerPellet": // come fantasmas
                pacman.setGhostImmunity(true);
                break;
            case "ExtraLife":
                pacman.addLife();
                break;
            case "SpeedBoost":
                pacman.setSpeed(pacman.getSpeed() + 1);
                break;
            default:
                break;
        }
    }
}
