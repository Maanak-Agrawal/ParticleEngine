package refactored.spatialMapping;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

import refactored.particles.ParticleSkeleton;
import refactored.utils.Vec2;

public class Node
{
    public static final byte CAPACITY = 127;
    private Vec2 size;
    private Vec2 pos;

    private Node tl;
    private Node tr;
    private Node bl;
    private Node br;

    ArrayList<ParticleSkeleton> entities;
    private boolean divided = false;

    public Node(Vec2 pos, Vec2 size)
    {
        this.pos = pos;
        this.size = size;
        entities = new ArrayList<>();
    }

    public void insert(ParticleSkeleton p)
    {
        if (!intersects(p.getPosition(), p.size()))
        {
            return;
        }

        if (divided)
        {
            Node child = getChild(p);
            if (child.containsFully(p.getPosition(), p.size()))
            {
                child.insert(p);
            }
            else
            {
                entities.add(p);
            }
            return;
        }
        
        entities.add(p);
        if (entities.size() > CAPACITY && size.x > 2 && size.y > 2)
        {
            subdivide();
            redistribute();
        }
    }

    public void remove(ParticleSkeleton p)
    {
        if (!intersects(p.getPosition(), p.size()))
        {
            return;
        }

        if (entities.remove(p))
        {
            return;
        }

        if (divided)
        {
            getChild(p).remove(p);
            return;
        }
    }

    public void getEntities(Vec2 pos, Vec2 size, ArrayList<ParticleSkeleton> out)
    {
        if (!intersects(pos, size))
        {
            return;
        }
        if (!divided)
        {
            out.addAll(entities);
        }
        else
        {
            tl.getEntities(pos, size, out);
            tr.getEntities(pos, size, out);
            bl.getEntities(pos, size, out);
            br.getEntities(pos, size, out);
        }
    }

    private void subdivide()
    {
        if (!divided)
        {
            divided = true;
            // subdivide
            Vec2 newSize = size.scaled(0.5);
            tl = new Node(pos.copy(), newSize);
            tr = new Node(new Vec2(pos.x + size.x / 2, pos.y), newSize);
            bl = new Node(new Vec2(pos.x, pos.y + size.y / 2), newSize);
            br = new Node(new Vec2(pos.x + size.x / 2, pos.y + size.y / 2), newSize); 
        }
    }

    private void redistribute()
    {
        ArrayList<ParticleSkeleton> old = new ArrayList<>();
        old.addAll(entities);
        entities.clear();
        for (ParticleSkeleton ps : old)
        {
            Node child = getChild(ps.getPosition());
            if (child.containsFully(ps.getPosition(), ps.size()))
            {
                child.insert(ps);
            }
            else
            {
                entities.add(ps);
            }
        }
    }

    private Node getChild(ParticleSkeleton ps)
    { return getChild(ps.getPosition()); }

    private Node getChild(Vec2 pos)
    {
        double midX = this.pos.x + size.x / 2.0;
        double midY = this.pos.y + size.y / 2.0;
        boolean left = pos.x < midX;
        boolean top = pos.y < midY;
        if (left && top) return tl;
        if (!left && top) return tr;
        if (left && !top) return bl;
        return br;
    }

    private boolean containsFully(Vec2 otherPos, Vec2 otherSize)
    {
        return (
            otherPos.x >= pos.x &&
            otherPos.y >= pos.y &&
            otherPos.x + otherSize.x <= pos.x + size.x &&
            otherPos.y + otherSize.y <= pos.y + size.y
        );        
    }

    private boolean intersects(Vec2 otherPos, Vec2 otherSize)
    {
        return !(
            otherPos.x > pos.x + size.x ||
            otherPos.x + otherSize.x < pos.x ||
            otherPos.y > pos.y + size.y ||
            otherPos.y + otherSize.y < pos.y    
        );
    }

    // DEBUG RENDERING:
    public void render(Graphics2D graphics2d)
    {
        graphics2d.setColor(new Color(255, 255, 255));
        graphics2d.drawRect((int)pos.x, (int)pos.y, (int)size.x, (int)size.y);
        if (divided)
        {
            tl.render(graphics2d);
            tr.render(graphics2d);
            bl.render(graphics2d);
            br.render(graphics2d);
        }
    }


}