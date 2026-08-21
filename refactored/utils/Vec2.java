package refactored.utils;

public class Vec2 {
    public double x;
    public double y;
    
    public Vec2() { this(0.0, 0.0); }

    public Vec2(double val) { this(val, val); }

    public Vec2(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public Vec2 copy()
    {
        return new Vec2(x, y);
    }

    public double from(Vec2 other)
    {
        return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }
    
    public Vec2 add(Vec2 other)
    {
        x += other.x;
        y += other.y;
        return this;
    }
    
    public Vec2 sub(Vec2 other)
    {
        x -= other.x;
        y -= other.y;
        return this;
    }

    public Vec2 mult(double scalar)
    {
        x *= scalar;
        y *= scalar;
        return this;
    }    

    public Vec2 divide(double scalar)
    {
        if (scalar == 0) { throw new ArithmeticException("Divison by zero inside of 'Vec2 divide'."); }
        x /= scalar;
        y /= scalar;
        return this;
    }

    public Vec2 scaled(double scalar)
    {
        return new Vec2(x * scalar, y * scalar);
    }

    public Vec2 zero()
    {
        x = 0.0;
        y = 0.0;
        return this;
    }

    public double dot(Vec2 other)
    {
        return x * other.x + y * other.y;
    }

    public Vec2 normalized()
    {
        double len = Math.sqrt(x * x + y * y);
        if (len != 0)
        {
            return new Vec2(x / len, y / len);
        }
        else
        {
            return copy();
        }
    }

    public boolean equals(Vec2 other)
    {
        return x == other.x && y == other.y;
    }   

    public String toString()
    {
        return "(" + x + ", " + y + ")";
    }
    
}
