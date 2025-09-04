import java.awt.*;
import java.io.Serializable;

public class Square extends Shape implements Serializable {

    public Square(int x, int y, int width, int height, Color color) {
        super(x, y, width, height, color);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }

    @Override
    public boolean contains(Point point) {
        return new Rectangle(x, y, width, height).contains(point);
    }

    @Override
    public Shape copy() {
        return new Square(x, y, width, height, color);
    }
}
