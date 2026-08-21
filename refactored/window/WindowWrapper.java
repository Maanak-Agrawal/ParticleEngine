package refactored.window;

import javax.swing.JFrame;

import refactored.utils.Vec2;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import java.util.PriorityQueue;

public class WindowWrapper extends JFrame 
{
    private Vec2 mousePos;
    private Vec2 size;
   
    private final double targetFps;
    private final double fpsSmoothAlpha = 0.1;
    
    
    public double fps;
    public PriorityQueue<Double> fpsHistory; 
    public double dt;

    private long lastTime = System.nanoTime();

    public WindowWrapper()
    { throw new IllegalArgumentException("Cannot construct Window without canvas object.");}
    
    public WindowWrapper(CanvasWrapper canvas)
    { this("Particle Engine", 60, new Vec2(800, 800), canvas); }

    public WindowWrapper(String title, double fps, double width, double height, CanvasWrapper canvas)
    { this(title, fps, new Vec2(width, height), canvas); }

    public WindowWrapper(String title, double fps, Vec2 size, CanvasWrapper canvas)
    {
        this.size = size;
        targetFps = fps;
        this.fps = fps;
        dt = 1 / fps;
        fpsHistory = new PriorityQueue<>();
        fpsHistory.add(fps);

        setTitle(title);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        canvas.setSize(getSize());
        add(canvas);

        setSize(getSize());
        setLocationRelativeTo(null); // center
        setVisible(true);

        mousePos = new Vec2();
        canvas.addMouseMotionListener(new MouseMotionAdapter()
            {
                @Override
                public void mouseMoved(MouseEvent e)
                {
                    Point p = e.getPoint();
                    mousePos.x = p.getX();
                    mousePos.y = p.getY();
                }
            }
        );
    }

    public Vec2 getMousePositionVec2()
    {
        return mousePos;
    }

    public Point getMousePosition()
    {
        return new Point((int) mousePos.x, (int) mousePos.y);
    }

    public Vec2 getSizeVec2()
    {
        return size;
    }

    public Dimension getSize()
    {
        return new Dimension((int) size.x, (int) size.y);
    }

    public void startFrame()
    {
        long now = System.nanoTime();
        dt = (now - lastTime) / 1_000_000_000.0;
        lastTime = now;

        double instantFps = 1.0 / dt;
        fps = fps * (1 - fpsSmoothAlpha) + instantFps * fpsSmoothAlpha;
        fpsHistory.add(fps);
        if (fpsHistory.size() > targetFps * 10)
        {
            fpsHistory.remove();
        }
    }

    public void endFrame()
    {
        long frameTime = System.nanoTime() - lastTime;
        double targetTime = 1_000_000_000.0 / targetFps;

        long sleepTime = (long)(targetTime - frameTime);
        long now = System.nanoTime();
        if (sleepTime > 0)
        {
            while (System.nanoTime() < now + sleepTime)
            {
                ;
            }   
        }
    }
    
}
