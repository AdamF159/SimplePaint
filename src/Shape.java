import java.awt.*;
import java.io.Serializable;

public abstract class Shape implements Serializable {

    protected int x, y, width, height;
    protected Color color;

    public Shape(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public abstract void draw(Graphics g);
    public abstract boolean contains(Point point);
    public abstract Shape copy();

    public void setColor(Color color) {
        this.color = color;
    }

    public void setPosition(Point point) {
        this.x = point.x;
        this.y = point.y;
    }
}
