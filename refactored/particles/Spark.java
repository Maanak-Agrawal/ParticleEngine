package refactored.particles;

import java.awt.Color;
import java.awt.Graphics2D;

import refactored.spatialMapping.QuadTree;
import refactored.utils.Vec2;

public class Spark extends ParticleSkeleton
{
    protected double residualSpeed;

    public Spark()
    { this(new Vec2(), 0.0, 0.0, new Vec2(), new Color(0));}
    
    /**
     * @brief Creates a fully constructed particle object
     * @param pos The initial position of the particle
     * @param radians The angle of the particle in radians
     * @param speed The speed of the particle in m/s (scalar)
     * @param color The color of the particle
     * @param acceleration The initial acceleration of the particle
     */
    public Spark(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color)
    {
        super(pos, radians, speed, acceleration, color);
        this.residualSpeed = initialSpeed;
    }

    public void init(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color)
    {
        super.initBase(pos, radians, speed, acceleration, color);
        this.residualSpeed = initialSpeed;
    }

    public void update(double dt, QuadTree qt)
    {
        vel.x += Math.cos(angle) * residualSpeed;
        vel.y += Math.sin(angle) * residualSpeed;
        double decay = 30;
        residualSpeed -= decay * dt;
        super.update(dt, qt);
    }

    public boolean dead()
    {
        return residualSpeed <= 0;
    }

    public Vec2 size()
    {
        int[] xPoints = new int[] {
            (int)(pos.x + Math.cos(angle) * residualSpeed * 3),
            (int)(pos.x + Math.cos(angle + Math.PI * 0.5) * residualSpeed * 0.5),
            (int)(pos.x + Math.cos(angle + Math.PI) * residualSpeed * 3),
            (int)(pos.x + Math.cos(angle - Math.PI * 0.5) * residualSpeed * 0.3)
        };
    
        int[] yPoints = new int[] {
            (int)(pos.y + Math.sin(angle) * residualSpeed  * 3),
            (int)(pos.y + Math.sin(angle + Math.PI * 0.5) * residualSpeed * 0.5),
            (int)(pos.y + Math.sin(angle + Math.PI) * residualSpeed * 3),
            (int)(pos.y + Math.sin(angle - Math.PI * 0.5) * residualSpeed * 0.3)
        };
        Vec2 x = new Vec2();
        Vec2 y = new Vec2();

        for (int x1 : xPoints)
        {
            if (x1 < x.x)
            {
                x.x = x1;
            }
            else if (x1 > x.y)
            {
                x.y = x1;
            }
        }

        for (int y1 : yPoints)
        {
            if (y1 < y.x)
            {
                y.x = y1;
            }
            else if (y1 > y.y)
            {
                y.y = y1;
            }
        }

        return new Vec2((x.y - x.x), (y.y - y.x));
    }

    public Vec2 renderPosition()
    {
        return getPosition();
    }

    public ParticleTypes type()
    {
        return ParticleTypes.Spark;
    }
    
    public void render(Graphics2D graphics2d)
    {
        int[] xPoints = new int[] {
            (int)(pos.x + Math.cos(angle) * residualSpeed * 3),
            (int)(pos.x + Math.cos(angle + Math.PI * 0.5) * residualSpeed * 0.5),
            (int)(pos.x + Math.cos(angle + Math.PI) * residualSpeed * 3),
            (int)(pos.x + Math.cos(angle - Math.PI * 0.5) * residualSpeed * 0.3)
        };

        int[] yPoints = new int[] {
            (int)(pos.y + Math.sin(angle) * residualSpeed  * 3),
            (int)(pos.y + Math.sin(angle + Math.PI * 0.5) * residualSpeed * 0.5),
            (int)(pos.y + Math.sin(angle + Math.PI) * residualSpeed * 3),
            (int)(pos.y + Math.sin(angle - Math.PI * 0.5) * residualSpeed * 0.3)
        };

        graphics2d.setColor(color);
        graphics2d.fillPolygon(xPoints, yPoints, 4);
    }
}

