package old;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Window extends JFrame{
  private Point mousePos;

  // ParticlePanel will be the JPanel
  public Window(String title, Panel panel) {
    this.setTitle(title); // sets the title
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // the big X will work

    this.setResizable(false); //  we wont be able to resize the screen
    this.add(panel);
    this.pack(); // adjusts window size to fit the panel
    this.setLocationRelativeTo(null); // Centers the window
    this.setVisible(true); // actually makes the window visible

    this.mousePos = new Point(0, 0);
    this.addMouseMotionListener(new MouseMotionAdapter() {
      @Override
      public void mouseMoved(MouseEvent e) {
        mousePos = e.getPoint(); // update mouse pos when moved
      }
    });
  }

  public Point getMousePosition() { 
    return this.mousePos;
  }
}