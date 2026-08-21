package refactored.window;

import java.awt.Canvas;
import java.awt.Color;

public class CanvasWrapper extends Canvas 
{
    public static final int BUFFERS = 2; 
    public final Color bg;

    public CanvasWrapper(Color bgCol)
    {
        super();
        
        bg = bgCol;
    }

    public void finishInit()
    {
        createBufferStrategy(BUFFERS);
        setBackground(bg);
    }
}
