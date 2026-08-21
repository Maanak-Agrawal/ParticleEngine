package refactored.core;

import java.awt.Graphics2D;
import java.util.ArrayList;

import refactored.allocator.ParticleAllocator;
import refactored.particles.ParticleSkeleton;
import refactored.spatialMapping.QuadTree;
import refactored.utils.Vec2;

public class ParticleSystem 
{
    private static final int THREAD_COUNT = 8;
    private ParticleAllocator allocator;
    private QuadTree quadTree;
    private boolean debug;

    public ParticleSystem(Vec2 size)
    {
        allocator = new ParticleAllocator();
        quadTree = new QuadTree(size);
        debug = true;
    }

    public ParticleAllocator getAllocator() { return allocator; }
    public QuadTree getQuadTree() { return quadTree; }
    public void switchDebug() { debug = !debug; }

    public void update(double dt)
    {
        ArrayList<ParticleSkeleton>  entities = new ArrayList<>();
        entities.addAll(allocator.getParticles());
        entities.addAll(allocator.getSparks());
        entities.addAll(allocator.getOutlinedParticles());
        entities.addAll(allocator.getOutlinedSparks());
        quadTree.clear();
        for (ParticleSkeleton p : entities)
        {
            quadTree.register(p);
        }
        
        Thread[] threads =  new Thread[THREAD_COUNT];
        int chunkSize = allocator.getTotalActive() / THREAD_COUNT;
        
        for (int i = 0; i < THREAD_COUNT; i++)
        {
            int start = i * chunkSize;
            int end = (i == THREAD_COUNT - 1) ? chunkSize * THREAD_COUNT : (start + chunkSize);
            threads[i] = new Thread(
                () ->
                {
                    for (int j = start; j < end; j++)
                    {
                        entities.get(j).update(dt, quadTree);
                    }
                }
            );
            threads[i].start();
        }

        for (Thread t : threads)
        {
            try
            {
                t.join();
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
            }
        }

        for (int i = entities.size() - 1; i >= 0; i--)
        {
            ParticleSkeleton ps = entities.get(i);
            if (ps.dead())
            {
                allocator.destroy(ps);
            }
        }
    }

    public void render(Graphics2D graphics2d)
    {
        ArrayList<ParticleSkeleton>  entities = new ArrayList<>();
        entities.addAll(allocator.getParticles());
        entities.addAll(allocator.getSparks());
        entities.addAll(allocator.getOutlinedParticles());
        for (ParticleSkeleton p : entities)
        {
            p.render(graphics2d);
        }
        
        if (debug)
        {
            quadTree.render(graphics2d);
        }

    }
}
