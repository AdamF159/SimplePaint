import java.awt.*;
import java.awt.geom.Path2D;
import java.io.Serializable;

public class Triangle extends Shape implements Serializable {

    public Triangle(int x, int y, int width, int height, Color color) {
        super(x, y, width, height, color);
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        int[] xPoints = {x, x + width / 2, x + width};
        int[] yPoints = {y + height, y, y + height};
        g.fillPolygon(xPoints, yPoints, 3);
    }

    @Override
    public boolean contains(Point point) {
        Path2D path = new Path2D.Double();
        path.moveTo(x, y + height);
        path.lineTo(x + (double) width / 2, y);
        path.lineTo(x + width, y + height);
        path.closePath();
        return path.    contains(point);
    }

    @Override
    public Shape copy() {
        return new Triangle(x, y, width, height, color);
    }
}
