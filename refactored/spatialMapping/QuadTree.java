package refactored.spatialMapping;

import java.awt.Graphics2D;
import java.util.ArrayList;

import refactored.particles.ParticleSkeleton;
import refactored.utils.Vec2;

public class QuadTree
{
    public static final byte CELL_SIZE = 16;
    private Vec2 size;
    private Node world;

    public QuadTree(Vec2 size)
    {
        this.size = size.copy();
        world = new Node(new Vec2(), size.copy());
    }

    public void register(ParticleSkeleton p)
    {
        world.insert(p);
    }

    public void remove(ParticleSkeleton p)
    {
        world.remove(p);
    }

    public ArrayList<ParticleSkeleton> query(ParticleSkeleton p)
    { return query(p.getPosition(), p.size()); }    

    public ArrayList<ParticleSkeleton> query(Vec2 pos, Vec2 size)
    {
        ArrayList<ParticleSkeleton> out = new ArrayList<>();
        world.getEntities(pos, size, out);
        return out;
    }

    public void clear()
    {
        world = new Node(new Vec2(), size.copy());
    }

    public void render(Graphics2D graphics2d)
    {
        world.render(graphics2d);
    }

}
