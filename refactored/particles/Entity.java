package refactored.particles;

import java.awt.Graphics2D;

import refactored.spatialMapping.QuadTree;
import refactored.utils.Vec2;

import java.awt.Color;

public interface Entity 
{
    void update(double dt, QuadTree qt);
    void render(Graphics2D graphics2D);

    Vec2 getPosition();
    Color getColor();    
}