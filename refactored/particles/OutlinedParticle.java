package refactored.particles;

import java.awt.Color;
import java.awt.Graphics2D;

import refactored.utils.Vec2;

public class OutlinedParticle extends Particle
{
    private static final double OUTLINE_THICKNESS = 2;
    private Color outlineColor;

    public OutlinedParticle()
    { this(new Vec2(), 0.0, 0.0, new Vec2(), Color.BLACK, 0.0, Color.BLACK); }

    public OutlinedParticle(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, double lifespan, Color outlineColor)
    {
        super(pos, radians, speed, acceleration, color, lifespan);
        this.outlineColor = outlineColor;
    }
    
    public void init(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, double lifespan, Color outlineColor)
    {
        super.initBase(pos, radians, speed, acceleration, color);
        this.lifespan = lifespan;
        this.outlineColor = outlineColor;
    }

    public ParticleTypes type()
    {
        return ParticleTypes.OutlinedParticle;
    }

    public void render(Graphics2D graphics2d)
    {
        graphics2d.setColor(outlineColor);
        int size = (int)(lifespan * 2 + OUTLINE_THICKNESS);
        graphics2d.fillOval((int)(pos.x - OUTLINE_THICKNESS / 2), (int)(pos.y - OUTLINE_THICKNESS / 2), size, size);
        super.render(graphics2d);
    }
}
