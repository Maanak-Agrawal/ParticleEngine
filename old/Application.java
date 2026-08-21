package old;
import java.awt.*;
import java.util.*;
import java.util.List;

public class Application {
  
  private static final int FPS = 60;
  private static final int MS_PER_SECOND = 1000/FPS;

  private static double getAngle() {
    Random r = new Random();
    return r.nextDouble() * 2.0 * Math.PI;
  }

  private static double getDouble(int range) {
    Random r = new Random();
    return r.nextDouble() * range;
  }

  public static Color getColor() {
    Random r = new Random();
    int c = (int) r.nextInt(200) + 25;
    Color color = new Color(c - (int) (Math.random() * 25), c - (int) (Math.random() * 25), c + 25);
    return color;
  }

  public static void main(String[] args) {
    List<Particle> particleList = new ArrayList<>();
    List<Spark> sparkList = new ArrayList<>();

    Panel panel = new Panel(particleList, sparkList);
    Window display = new Window("Particle Engine", panel);

    long lastTime = System.currentTimeMillis();
    long currentTime = System.currentTimeMillis();
    long ellapsedTime = currentTime - lastTime;

    boolean running = true;
    Point mousePos;
    while (running) {
      currentTime = System.currentTimeMillis();
      ellapsedTime = currentTime - lastTime;

      if (ellapsedTime < MS_PER_SECOND) {
        try {
          Thread.sleep(MS_PER_SECOND - ellapsedTime); // Wait to maintain FPS
        } 
        catch (InterruptedException e) {
          e.printStackTrace();
        }
        continue; // Skip this loop iteration if we're running too fast
      }
      lastTime = System.currentTimeMillis();

      // Add a new particle based on mouse position
      mousePos = display.getMousePosition();
      if (mousePos != null) {
        for(int i = 0; i < 2; i++) {
          particleList.add(new Particle(mousePos.getX(), mousePos.getY(), getAngle(), getDouble(7), getDouble(8), getColor()));
          sparkList.add(new Spark(mousePos.getX(), mousePos.getY(), getAngle(), getDouble(8), getColor()));
        }
        System.out.println("Spark count: " + sparkList.size() + " Particle count: " + particleList.size());
      }

      // Update and remove particles if needed
      Iterator<Particle> particleIterator = particleList.iterator();
      while (particleIterator.hasNext()) {
        Particle particle = particleIterator.next();
        if (particle.update()) {
          particleIterator.remove();  // Safely removes the particle
        }
      }

      Iterator<Spark> sparkIterator = sparkList.iterator();
      while (sparkIterator.hasNext()) {
        Spark spark = sparkIterator.next();
        if (spark.update()) {
          sparkIterator.remove();  // Safely removes the particle
        }
      }

      // Repaint the panel to display the particles
      panel.paint(particleList, sparkList);

    } // while
  } // main
}
