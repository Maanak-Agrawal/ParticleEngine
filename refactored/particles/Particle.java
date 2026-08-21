package refactored.particles;

import java.awt.Color;
import java.awt.Graphics2D;

import refactored.spatialMapping.QuadTree;
import refactored.utils.Vec2;

public class Particle extends ParticleSkeleton 
{
    protected double lifespan;

    public Particle() { this(new Vec2(), 0.0, 0.0, new Vec2(), Color.BLACK, -1); }
    
    public Particle(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, double lifespan)
    {
        super(pos, radians, speed, acceleration, color);
        this.lifespan = lifespan;
    }

    public void init(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, double lifespan)
    {
        super.initBase(pos, radians, speed, acceleration, color);
        this.lifespan = lifespan;
    }

    public void update(double dt, QuadTree qt)
    {
        super.update(dt, qt);
        double decay = 60;
        lifespan -= decay * dt;
    }
    
    public void render(Graphics2D graphics2d)
    {
        graphics2d.setColor(color);
        int size = (int) (lifespan * 2);
        graphics2d.fillOval((int)(pos.x), (int)(pos.y), size, size);
    }

    public double getLifespan()
    {
        return lifespan;
    }

    public boolean dead()
    {
        return lifespan <= 0;
    }

    public Vec2 size()
    {
        return new Vec2(lifespan * 2, lifespan * 2);
    }

    public Vec2 renderPosition()
    {
        return getPosition();
    }

    public ParticleTypes type()
    {
        return ParticleTypes.Particle;
    }

    public boolean equals(Particle other)
    {
        return super.equals(other) && (
            lifespan == other.getLifespan()
        );
    }

    public String toString()
    {
        return "Particle\n\tLifespan (ms) " + lifespan + "\nSkeleton info:" + super.toString();
    }
    
}
