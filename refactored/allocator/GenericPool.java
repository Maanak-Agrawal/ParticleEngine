package refactored.allocator;

import java.util.ArrayList;
import java.util.Stack;
import java.util.function.Supplier;

import refactored.particles.ParticleSkeleton;


public class GenericPool<T extends ParticleSkeleton> 
{
    private ArrayList<T> active;
    private Stack<T> freeList;
    private Supplier<T> factory;

    public GenericPool(Supplier<T> factory)
    {
        this.factory = factory;
        active = new ArrayList<>();
        freeList = new Stack<>();
    }

    public T create()
    {
        if (!freeList.isEmpty()) { return freeList.pop(); }
        else 
        {
            T entity = factory.get();
            active.add(entity);
            return entity;
        }
    }

    public void destroy(T entity)
    {
        freeList.add(entity);
        active.remove(entity);
    }

    public ArrayList<T> getActive()
    {
        return active;
    }

}
