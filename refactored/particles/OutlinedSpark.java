package refactored.particles;

import java.awt.Color;
import java.awt.Graphics2D;

import refactored.utils.Vec2;

public class OutlinedSpark extends Spark 
{
    private static final double OUTLINE_SCALAR = 1.25;
    private Color outlineColor;

    public OutlinedSpark()
    { this(new Vec2(), 0.0, 0.0, new Vec2(), Color.BLACK, Color.BLACK); }

    public OutlinedSpark(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, Color outlineColor)
    {
        super(pos, radians, speed, acceleration, color);
        this.outlineColor = outlineColor;
    }
    
    public void init(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, Color outlineColor)
    {
        super.initBase(pos, radians, speed, acceleration, color);
        this.residualSpeed = initialSpeed;
        this.outlineColor = outlineColor;
    }

    public ParticleTypes type()
    {
        return ParticleTypes.OutlinedSpark;
    }

    public void render(Graphics2D graphics2d)
    {
        int[] xPoints = new int[] {
            (int)(pos.x + Math.cos(angle) * OUTLINE_SCALAR * residualSpeed * 3),
            (int)(pos.x + Math.cos(angle + Math.PI * 0.5) * OUTLINE_SCALAR * residualSpeed * 0.5),
            (int)(pos.x + Math.cos(angle + Math.PI) * OUTLINE_SCALAR * residualSpeed * 3),
            (int)(pos.x + Math.cos(angle - Math.PI * 0.5) * OUTLINE_SCALAR * residualSpeed * 0.3)
        };

        int[] yPoints = new int[] {
            (int)(pos.y + Math.sin(angle) * OUTLINE_SCALAR * residualSpeed * 3),
            (int)(pos.y + Math.sin(angle + Math.PI * 0.5) * OUTLINE_SCALAR * residualSpeed * 0.5),
            (int)(pos.y + Math.sin(angle + Math.PI) * OUTLINE_SCALAR * residualSpeed * 3),    
            (int)(pos.y + Math.sin(angle - Math.PI * 0.5) * OUTLINE_SCALAR * residualSpeed * 0.3)
        };

        graphics2d.setColor(outlineColor);
        graphics2d.fillPolygon(xPoints, yPoints, 4);        
        super.render(graphics2d);
    }

}
