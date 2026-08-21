package old;
import java.util.List;
import java.util.ArrayList;

import javax.swing.*;
import java.awt.*;

// so this is what we actually draw on.
public class Panel extends JPanel {
  private static final int screenWidth = 800;
  private static final int screenHeight = 400;
  private List<Particle> particleList;
  private List<Spark> sparksList;

  public Panel(List<Particle> particleList, List<Spark> sparks) {
    this.setPreferredSize(new Dimension(screenWidth, screenHeight));
    this.particleList = new ArrayList<Particle>(particleList);
    this.sparksList = new ArrayList<Spark>(sparks);
  }

  public void paint(List<Particle> newParticleList, List<Spark> newSparks) {
    this.particleList = new ArrayList<Particle>(newParticleList);
    this.sparksList = new ArrayList<Spark>(newSparks);
    repaint();
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g;
    g.setColor(Color.BLACK); // sets the drawing color to be black
    g.fillRect(0, 0, getWidth(), getHeight()); // clears the screen
    for (Particle particle : this.particleList) {
      if ((particle.getX() > 0  && particle.getX() < screenWidth) && (particle.getY() > 0  && particle.getY() < screenHeight)) {
        particle.draw(g2d);
      }
    }
    for (Spark spark : this.sparksList) {
      // if ((spark.getX() > 0  && spark.getX() < screenWidth) && (spark.getY() > 0  && spark.getY() < screenHeight)) {
        spark.draw(g2d);
      // }
    }
  }
}
