import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;

public class DrawArea extends JPanel {
    private final ShapeManager shapeManager;
    private String currentAction = "Circle";
    private Color currentColor = Color.BLACK;
    private Point startPoint;
    private Shape selectedShapeForCopy = null;
    private boolean drawingMode = false;
    public DrawArea() {
        setBackground(Color.WHITE);
        shapeManager = new ShapeManager();
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                startPoint = e.getPoint();
                switch (currentAction) {
                    case "Color":
                        Shape shape = shapeManager.getShapeAt(startPoint);
                        if (shape != null) {
                            shape.setColor(currentColor);
                            repaint();
                        }
                        break;
                    case "Delete":
                        shapeManager.deleteShapeAt(startPoint);
                        repaint();
                        break;
                    case "Copy":
                        if (selectedShapeForCopy == null) {
                            selectedShapeForCopy = shapeManager.getShapeAt(startPoint);
                        } else {
                            shapeManager.placeCopiedShape(selectedShapeForCopy.copy(), startPoint);
                            selectedShapeForCopy = null;
                            repaint();
                        }
                        break;
                    case "Draw":
                        drawingMode = true;
                        shapeManager.addShape(new Square(startPoint.x, startPoint.y, 5, 5, currentColor));
                        repaint();
                        break;
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if ("Draw".equals(currentAction)) {
                    drawingMode = false;
                } else if (!"Color".equals(currentAction) && !"Delete".equals(currentAction) && !"Copy".equals(currentAction)) {
                    Point endPoint = e.getPoint();
                    shapeManager.addShape(createShape(startPoint, endPoint));
                    repaint();
                }
            }
        });

        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if ("Draw".equals(currentAction) && drawingMode) {
                    Point currentPoint = e.getPoint();
                    shapeManager.addShape(new Square(currentPoint.x, currentPoint.y, 5, 5, currentColor));
                    repaint();
                }
            }
        });
    }

    private Shape createShape(Point startPoint, Point endPoint) {
        int x = Math.min(startPoint.x, endPoint.x);
        int y = Math.min(startPoint.y, endPoint.y);
        int width = Math.abs(startPoint.x - endPoint.x);
        int height = Math.abs(startPoint.y - endPoint.y);

        switch (currentAction) {
            case "Circle":
                return new Circle(x, y, width, height, currentColor);
            case "Square":
                return new Square(x, y, width, height, currentColor);
            case "Triangle":
                return new Triangle(x, y, width, height, currentColor);
            default:
                return null;
        }
    }

    public void setCurrentAction(String action) {
        this.currentAction = action;
    }

    public void setCurrentColor(Color color) {
        this.currentColor = color;
    }

    public void saveShapesToFile(File file) throws IOException {
        shapeManager.saveToFile(file);
    }

    public void loadShapesFromFile(File file) throws IOException, ClassNotFoundException {
        shapeManager.loadFromFile(file);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        shapeManager.drawShapes(g);
    }
}
