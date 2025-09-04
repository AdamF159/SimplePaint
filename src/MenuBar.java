import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class MenuBar extends JMenuBar {
    public MenuBar(DrawArea drawArea) {
        JMenu fileMenu = new JMenu("File");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem loadItem = new JMenuItem("Load");

        fileMenu.add(saveItem);
        fileMenu.add(loadItem);

        JMenu figureMenu = new JMenu("Figure");
        JMenuItem circleItem = new JMenuItem("Circle");
        JMenuItem squareItem = new JMenuItem("Square");
        JMenuItem triangleItem = new JMenuItem("Triangle");

        figureMenu.add(circleItem);
        figureMenu.add(squareItem);
        figureMenu.add(triangleItem);

        JMenu editMenu = new JMenu("Edit");
        JMenuItem colorItem = new JMenuItem("Color");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem deleteItem = new JMenuItem("Delete");

        editMenu.add(colorItem);
        editMenu.add(copyItem);
        editMenu.add(deleteItem);

        JMenuItem drawItem = new JMenuItem("Draw");

        add(fileMenu);
        add(figureMenu);
        add(editMenu);
        add(drawItem);

        saveItem.addActionListener(_ -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                try {
                    drawArea.saveShapesToFile(file);
                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(null, "Failed to save file", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        loadItem.addActionListener(_ -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                try {
                    drawArea.loadShapesFromFile(file);
                } catch (IOException | ClassNotFoundException ex) {
                    JOptionPane.showMessageDialog(null, "Failed to load file", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        circleItem.addActionListener(_ -> drawArea.setCurrentAction("Circle"));
        squareItem.addActionListener(_ -> drawArea.setCurrentAction("Square"));
        triangleItem.addActionListener(_ -> drawArea.setCurrentAction("Triangle"));
        drawItem.addActionListener(_ -> drawArea.setCurrentAction("Draw"));
        colorItem.addActionListener(_ -> {
            Color selectedColor = JColorChooser.showDialog(null, "Choose a color", Color.BLACK);
            if (selectedColor != null) {
                drawArea.setCurrentColor(selectedColor);
                drawArea.setCurrentAction("Color");
            }
        });
        copyItem.addActionListener(_ -> drawArea.setCurrentAction("Copy"));
        deleteItem.addActionListener(_ -> drawArea.setCurrentAction("Delete"));
    }
}
