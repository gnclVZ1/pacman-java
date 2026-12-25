import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class CollectibleItems extends Items{

    public CollectibleItems(int x, int y){
        super(x,y);
    }

    public Position getPosition(){
        return super.getPosition();
    }


    @Override
    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF")); // Set color to white
        graphics.setCharacter(getPosition().getX(), getPosition().getY(), new TextCharacter('•', TextColor.Factory.fromString("#FFFFFF"), TextColor.ANSI.DEFAULT));
    }
}
