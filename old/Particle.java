package old;
import java.awt.*;

public class Particle {
  private double x;
  private double y;
  private double angle;
  private double speed;
  private double timer;
  private Color color;

  public Particle(double x, double y, double angle, double speed, double timer, Color color) {
    this.x = x;
    this.y = y;
    this.angle = angle;
    this.speed = speed;
    this.timer = timer;
    this.color = color;
  }  

  public double getX() { 
    return this.x;
  }

  public double getY() { 
    return this.y;
  }


  public boolean update() { 
    this.x +=  Math.cos(this.angle) * this.speed;
    this.y +=  Math.sin(this.angle) * this.speed;
    this.timer -= 0.1;
    return this.timer <= 0;
  }

  public void draw(Graphics2D g) {

    g.setColor(this.color);
    g.fillOval((int) this.x,(int) this.y, (int) this.timer * 2, (int) this.timer * 2);
  }
}
