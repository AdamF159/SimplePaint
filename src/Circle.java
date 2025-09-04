import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.io.Serializable;

public class Circle extends Shape implements Serializable {

    public Circle(int x, int y, int width, int height, Color color) {
        super(x, y, width, height, color);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, width, height);
    }

    @Override
    public boolean contains(Point point) {
        Ellipse2D ellipse = new Ellipse2D.Double(x, y, width, height);
        return ellipse.contains(point);
    }

    @Override
    public Shape copy() {
        return new Circle(x, y, width, height, color);
    }
}
