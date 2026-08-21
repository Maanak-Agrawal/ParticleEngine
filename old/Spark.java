package old;
import java.awt.*;

public class Spark {
  private double x;
  private double y;
  private double angle;
  private double speed;
  private Color color;

  public Spark(double x, double y, double angle, double speed, Color color) {
    this.x = x;
    this.y = y;
    this.angle = angle;
    this.speed = speed;
    this.color = color;
  }  

  public double getX() {
    return this.x;
  }

  public double getY() {
    return this.y;
  }

  public boolean update() { 
    this.x += Math.cos(this.angle) * this.speed;
    this.y += Math.sin(this.angle) * this.speed;

    this.speed = Math.max(0, this.speed - 0.1);
    return this.speed == 0;
  }

  public void draw(Graphics2D g2d) {
    int[] xPoints = {
      (int) (this.x + Math.cos(this.angle) * this.speed * 3),   // Forward point
      (int) (this.x + Math.cos(this.angle + Math.PI * 0.5) * this.speed * 0.5),  // Left point
      (int) (this.x + Math.cos(this.angle + Math.PI) * this.speed * 3), // Back point
      (int) (this.x + Math.cos(this.angle - Math.PI * 0.5) * this.speed * 0.5) // Right point
    };

    int[] yPoints = {
      (int) (this.y + Math.sin(this.angle) * this.speed * 3), // forward
      (int) (this.y + Math.sin(this.angle + Math.PI * 0.5) * this.speed * 0.5), // left 
      (int) (this.y + Math.sin(this.angle + Math.PI) * this.speed * 3), // back
      (int) (this.y + Math.sin(this.angle - Math.PI * 0.5)  * this.speed * 0.5) // right
    };


    g2d.setColor(this.color);
    g2d.fillPolygon(xPoints, yPoints, 4);
  }
}  
