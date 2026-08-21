package refactored.allocator;

import refactored.particles.Particle;
import refactored.particles.ParticleSkeleton;
import refactored.particles.Spark;
import refactored.utils.Vec2;

import java.awt.Color;
import java.util.ArrayList;

import refactored.particles.OutlinedParticle;
import refactored.particles.OutlinedSpark;

public class ParticleAllocator 
{
    private GenericPool<Particle> particlePool; 
    private GenericPool<OutlinedParticle> outlinedParticlePool; 

    private GenericPool<Spark> sparkPool;
    private GenericPool<OutlinedSpark> outlinedSparkPool; 


    public ParticleAllocator()
    {
        particlePool = new GenericPool<>(() -> new Particle());
        outlinedParticlePool = new GenericPool<>(() -> new OutlinedParticle());
        
        sparkPool = new GenericPool<>(() -> new Spark());
        outlinedSparkPool = new GenericPool<>(() -> new OutlinedSpark());
    }

    // -------------------------------  GETTERS ---------------------------------------------
    public ArrayList<Particle> getParticles()
    {
        return particlePool.getActive();
    }

    public ArrayList<OutlinedParticle> getOutlinedParticles()
    {
        return outlinedParticlePool.getActive();
    }

    public ArrayList<Spark> getSparks()
    {
        return sparkPool.getActive();
    }

    public ArrayList<OutlinedSpark> getOutlinedSparks()
    {
        return outlinedSparkPool.getActive();
    }

    public int getTotalActive()
    {
        return getParticles().size() + getOutlinedParticles().size() + getSparks().size() + getOutlinedParticles().size();
    }

    // ---------------------------------------- DESTROYERS -----------------------------------------------------
    public void destroy(ParticleSkeleton p)
    {
        ((GenericPool<ParticleSkeleton>)p.pool).destroy(p);
    }

    public void destroy(Particle p)
    {
        particlePool.destroy(p);
    }

    public void destroy(OutlinedParticle p)
    {
        outlinedParticlePool.destroy(p);
    }

    public void destroy(Spark p)
    {
        sparkPool.destroy(p);
    }
    
    public void destroy(OutlinedSpark p)
    {
        outlinedSparkPool.destroy(p);
    }
    // ----------------------------- CREATE METHODS ------------------------------------------
    public Particle createParticle(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, double lifespan)
    {
        Particle p = particlePool.create();
        p.pool = particlePool;
        p.init(pos, radians, speed, acceleration, color, lifespan);   
        return p;
    }
    
    public OutlinedParticle createOutlinedParticle(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, double lifespan, Color outlineColor)
    {
        OutlinedParticle p = outlinedParticlePool.create();
        p.pool = outlinedParticlePool;
        p.init(pos.copy(), radians, speed, acceleration, color, lifespan, outlineColor);   
        return p;
    }
    
    public Spark createSpark(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color)
    {
        Spark s = sparkPool.create();
        s.pool = sparkPool;
        s.init(pos, radians, speed, acceleration, color);   
        return s;
    }
    
    public OutlinedSpark createOutlinedSpark(Vec2 pos, double radians, double speed, Vec2 acceleration, Color color, Color outlineColor)
    {
        OutlinedSpark s = outlinedSparkPool.create();
        s.pool = outlinedSparkPool;
        s.init(pos, radians, speed, acceleration, color, outlineColor);   
        return s;
    }

}