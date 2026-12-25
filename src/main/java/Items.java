import com.googlecode.lanterna.graphics.TextGraphics;

public abstract class Items {
    private Position position;

    public Items(int x, int y){
        this.position = new Position(x, y);
    }

    public abstract void draw(TextGraphics graphics);

    public Position getPosition(){
        return this.position;
    }

    public void setPosition(Position position){
        this.position=position;
    }
}
