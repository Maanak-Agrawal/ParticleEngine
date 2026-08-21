package refactored;

import refactored.allocator.ParticleAllocator;
import refactored.core.ParticleSystem;
import refactored.utils.MRandom;
import refactored.utils.Vec2;
import refactored.window.CanvasWrapper;
import refactored.window.WindowWrapper;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.util.HashMap;

public class Main 
{
    private static CanvasWrapper canvas = new CanvasWrapper(new Color(55, 55, 55));
    private static WindowWrapper window = new WindowWrapper("Particle Engine", 240, 800, 650, canvas);
    private static BufferStrategy bufferStrategy = canvas.getBufferStrategy();

    private static ParticleSystem particleSystem = new ParticleSystem(new Vec2(canvas.getWidth(), canvas.getHeight()));
    public static void main(String[] args)
    {
        HashMap<Integer, Integer> idk = new HashMap<>();

        ParticleAllocator pa = particleSystem.getAllocator();
        canvas.finishInit();
        bufferStrategy = canvas.getBufferStrategy();

        while (window.isActive())
        {
            window.startFrame();

            if (MRandom.random(1.0) < 0.5)
            {
                Vec2 mousePos = window.getMousePositionVec2();

                for (int i = 0; i < MRandom.randInt(15, 2); i++)
                {
                    
                    int base = MRandom.randInt(200, 25);
                    int r = base - MRandom.randInt(25, 1);
                    int g = base - MRandom.randInt(25, 1);
                    int b = base + 25;

                    double angle = MRandom.randAngle();
                    
                    double speed = MRandom.random(24);
                   
                    pa.createSpark(mousePos.copy(), angle, speed, new Vec2(), new Color(r, g, b));
                    pa.createOutlinedSpark(mousePos.copy(), angle, speed, new Vec2(), new Color(r, g, b), new Color(0, 0, 0));
                    
                    
                    speed = MRandom.random(600);
                    double size = MRandom.random(60) / 2;
                    pa.createParticle(mousePos.copy().sub(new Vec2(size, size)), angle, speed, new Vec2(), new Color(r, g, b), size);
                    pa.createOutlinedParticle(mousePos.copy().sub(new Vec2(size, size)), angle, speed, new Vec2(), new Color(r, g, b), size, new Color(0, 0, 0));
                }
            }
            if (MRandom.random(1.0)  < 0.25)
            {
                pa.createOutlinedParticle(new Vec2(canvas.getWidth() / 2, canvas.getHeight() / 2), MRandom.randAngle(), MRandom.random(600), new Vec2(), new Color(0, 0, 0), MRandom.random(75), new Color(255, 255, 255));
            }

            particleSystem.update(window.dt);

            Graphics2D g = (Graphics2D)bufferStrategy.getDrawGraphics();
            g.clearRect(0, 0, canvas.getWidth(), canvas.getHeight()); 

            particleSystem.render(g);

            bufferStrategy.show();

            System.out.printf("%.2f\t|\t%d\n", window.fps, pa.getTotalActive());
            window.endFrame();
        }
    }

}
