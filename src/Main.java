import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
                                       @Override
                                       public void run() {
                                           JFrame frame = new JFrame("Paint");
                                           DrawArea drawArea = new DrawArea();
                                           frame.add(drawArea);
                                           frame.setJMenuBar(new MenuBar(drawArea));
                                           frame.setSize(800, 600);
                                           frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                                           frame.setVisible(true);

                                       }
                                   }

        );
    }
}
