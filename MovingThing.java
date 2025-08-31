import java.awt.Color;
import java.awt.Graphics;


/**
*represents moving things
*/


public abstract class MovingThing implements Mover
  {
    private int xPosition;
    private int yPosition;
    private int width;
    private int height;
    private int speed;

    public MovingThing()
    {
      xPosition = 0;
      yPosition = 0;
      width = 0;
      height = 0;
      speed = 0;
    }

    public MovingThing (int x, int y)
    {
      xPosition = x;
      xPosition = y;
      width = 20;
      height = 20;
      speed = 10;
    }

    public MovingThing(int x, int y, int w, int h, int s)
    {
      xPosition = x;
      yPosition = y;
      width = w;
      height = h;
      speed = s;
    }

    ///////////////////////////////////////////////////////////

    public void setPosition(int x, int y)
    {
      xPosition = x;
      yPosition = y;
    }

    public void setX(int x)
    {
      xPosition = x;
    }

    public void setY(int y)
    {
      yPosition = y;
    }

    public int getX()
    {
      return xPosition;
    }

    public int getY()
    {
      return yPosition;
    }

    public int getWidth()
    {
      return width;
    }

    public int getHeight()
    {
      return height;
    }

    public int getSpeed()
    {
      return speed;
    }

    public void setWidth(int w)
    {
      width = w;
    }

    public void setHeight(int h)
    {
      height = h;
    }

    public void setSpeed(int s)
    {
      speed = s;
    }

    public abstract void move(String direction);

    public abstract void draw(Graphics window);

    public String toString()
    {
      return xPosition + " " + yPosition + " " + width + " " + height + " " + speed;
    }

    
    
  }
