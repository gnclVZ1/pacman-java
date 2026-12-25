import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.Arrays;
import java.util.List;

public class Pacman extends MultiPositionElement {
    private boolean ghostImmunity;
    private int lives;
    private int speed;
    private int score;
    public Pacman(int x, int y) {

        super(Arrays.asList(
                new Position(x, y),
                new Position(x + 1, y),
                new Position(x, y + 1),
                new Position(x + 1, y + 1)
        ));

        this.ghostImmunity = false;
        this.lives = 3;
        this.speed = 1;
        this.score = 0;
    }

    @Override
    public void draw(TextGraphics graphics) {
        if (graphics == null) {
            return;
        }
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFF00"));
        for (Position position : getPositions()) {
            graphics.setCharacter(position.getX(), position.getY(), new TextCharacter('P', TextColor.Factory.fromString("#FFFF00"), TextColor.ANSI.DEFAULT));
        }
    }

    public void moveUp() {
        for (Position position : getPositions()) {
            position.setY(position.getY() - 1);
        }
    }

    public void moveDown() {
        for (Position position : getPositions()) {
            position.setY(position.getY() + 1);
        }
    }

    public void moveRight() {
        for (Position position : getPositions()) {
            position.setX(position.getX() + 1);
        }
    }

    public void moveLeft() {
        for (Position position : getPositions()) {
            position.setX(position.getX() - 1);
        }
    }

    // Setters and Getters for Ghost Immunity, Lives, and Speed
    public void setGhostImmunity(boolean immunity) {
        this.ghostImmunity = immunity;
    }

    public boolean isGhostImmune() {
        return this.ghostImmunity;
    }

    public void addLife() {
        this.lives++;
    }

    public void loseLife() {
        this.lives--;
    }

    public int getLives() {
        return lives;
    }

    public int getSpeed() {
        return this.speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
    public int getScore() {
        return score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public void setPosition(List<Position> positions){
        if (positions == null) {
            return;
        }
        this.setPositions(positions);
    }



}
