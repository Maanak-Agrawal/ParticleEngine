package refactored.particles;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

import refactored.allocator.GenericPool;
import refactored.spatialMapping.QuadTree;
import refactored.utils.Vec2;

public abstract class ParticleSkeleton implements Entity 
{
    public GenericPool<?> pool;
    protected Vec2 pos; // the center position of the particle
   
    protected Vec2 vel; // cos(radians) * speed, sin(radians) * speed
    protected Vec2 acceleration; // any acceleration to be added onto the velocity (cleared after update is called)
   
    protected double angle; // angle of the particles movement in radians
    protected double initialSpeed; // initial speed of the particles movement.
    
    protected Color color; // the color of the particle

    protected ArrayList<ParticleSkeleton> collidingParticles;

    /**
     * @brief Creates a fully constructed particle object
     * @param pos The initial position of the particle
     * @param radians The angle of the particle in radians
     * @param speed The speed of the particle in m/s (scalar)
     * @param color The color of the particle
     * @param acceleration The initial acceleration of the particle
     */
    public ParticleSkeleton(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color)
    {
        collidingParticles = new ArrayList<>();
        initBase(pos, radians, speed, acceleration, color);
    }

    public void initBase(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color)
    {
        collidingParticles.clear();
        this.pos = pos;
        this.angle = radians;
        this.initialSpeed = speed;
        this.vel = new Vec2(Math.cos(radians) * speed, Math.sin(radians) * speed);
        this.acceleration = acceleration;
        this.color = color;
    }
    
    public void update(double dt, QuadTree qt)
    {
        collidingParticles = qt.query(this);
        for (ParticleSkeleton p : collidingParticles)
        {
            // check if we collide with the other particle:
            if (colliding(p))
            {
                Vec2 normal = pos.copy().sub(p.getPosition()).normalized();
                Vec2 relative = vel.copy().sub(p.getVelocity());
                double alongNormal = relative.dot(normal);
                if (alongNormal > 0)
                {
                    continue;
                }
                double restitution = 0.8;
                double impulse = -(1 + restitution) * alongNormal;
                impulse /= 2;
                Vec2 impulseVec = normal.copy().mult(impulse);
                vel.add(impulseVec);
                p.getVelocity().sub(impulseVec);
            }
        }
        vel.add(acceleration.scaled(dt));
        pos.add(vel.scaled(dt));
        acceleration.zero();
    }

    public abstract void render(Graphics2D graphics2D);

    private boolean colliding(ParticleSkeleton other)
    {
        Vec2 otherPos = other.getPosition();
        Vec2 otherSize = other.size().scaled(0.5);
        Vec2 size = size().scaled(0.5);
        return !(
            pos.x + size.x < otherPos.x ||           // this is left of other
            pos.x > otherPos.x + otherSize.x ||      // this is right of other
            pos.y + size.y < otherPos.y ||           // this is above other
            pos.y > otherPos.y + otherSize.y         // this is below other
        );
    }

    public Vec2 getPosition()
    {
        return pos; 
    }

    public Vec2 getVelocity()
    {
        return vel;
    }
   
    public Vec2 getAcceleration()
    {
        return acceleration;
    }

    public double getAngle()
    {
        return angle;
    }

    public double getInitialSpeed()
    {
        return initialSpeed;
    }

    public Color getColor()
    {
        return color;
    }    

    public abstract boolean dead();
    public abstract Vec2 size();
    public abstract Vec2 renderPosition();
    public abstract ParticleTypes type();
    

    public boolean equals(ParticleSkeleton other)
    {
        return (
            pos.equals(other.getPosition()) &&
            vel.equals(other.getVelocity()) &&
            acceleration.equals(other.getAcceleration()) &&
            angle == other.getAngle() &&
            initialSpeed == other.getInitialSpeed() &&
            color.equals(other.getColor())
        ); 
    }

    public String toString()
    {
        return  "Particle at " + pos 
                + ":\n\tVel: " + vel
                + "\n\tAcceleration: " + acceleration
                + "\n\tAngle (rad): " + angle + "\t(deg) " + Math.toDegrees(angle)
                + "\n\tInitial Speed (scalar) " + initialSpeed
                + "\b\tColor: " + color
            ;
    }

}
