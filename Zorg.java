import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

public class Zorg extends MovingThing
  {
    private Image image;

    public Zorg()
    {
      this(0, 0, 30, 30, 0);
    }

    public Zorg(int x, int y)
    {
      this(x, y, 30, 30, 0);
    }

    public Zorg(int x, int y, int s)
    {
      this(x, y, s, 30, 0);
    }

    public Zorg(int x, int y, int w, int h, int s)
    {
    super(x, y, w, h, s);
    try
      {
        URL url = getClass().getResource("ZorgGunner.png");
        ImageIcon icon = new ImageIcon(url);
        image = icon.getImage();
      }
    finally
    {

    };
    }

    public void move(String direction)
    {
      
    }

    public void paint(Graphics window)
    {
    window.drawImage(image, getX(), getY(), getWidth(), getHeight(), null);
    }
    public void draw(Graphics window)
    {

    }
  }
