import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.List;

public abstract class MultiPositionElement {
    private List<Position> positions;

    public MultiPositionElement(List<Position> positions) {
        this.positions = positions;
    }

    public List<Position> getPositions() {
        return positions;
    }

    public void setPositions(List<Position> positions) {
        this.positions = positions;
    }

    public abstract void draw(TextGraphics graphics);
}
