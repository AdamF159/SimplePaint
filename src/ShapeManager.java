import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.Graphics;
import java.awt.Point;

public class ShapeManager implements Serializable {

    private final List<Shape> shapes;

    public ShapeManager() {
        shapes = new ArrayList<>();
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    public void drawShapes(Graphics g) {
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }

    public Shape getShapeAt(Point point) {
        for (Shape shape : shapes) {
            if (shape.contains(point)) {
                return shape;
            }
        }
        return null;
    }

    public void deleteShapeAt(Point point) {
        shapes.removeIf(shape -> shape.contains(point));
    }

    public void placeCopiedShape(Shape shape, Point point) {
        shape.setPosition(point);
        shapes.add(shape);
    }

    public void saveToFile(File file) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(shapes);
        }
    }

    public void loadFromFile(File file) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            List<Shape> loadedShapes = (List<Shape>) in.readObject();
            shapes.clear();
            shapes.addAll(loadedShapes);
        }
    }
}
