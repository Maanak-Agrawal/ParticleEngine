package refactored.utils;

public class MRandom 
{
    public static double random(double range, double offset)
    {
        return (Math.random() * range) + offset;
    }

    public static double random(double range)
    {
        return random(range, 0.0);
    }    

    public static int randInt(int range, int offset)
    {
        return (int)(random(range, offset));
    }

    public static int randInt(int range)
    {
        return randInt(range, 0);
    }

    public static double randAngle()
    {
        return random(2 * Math.PI, 0.0);
    }

}
