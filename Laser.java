import java.awt.*;
import java.net.URL;
import javax.swing.ImageIcon;
import java.util.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.*;

public class Laser extends MovingThing {
  private Image laserBlast;
  private boolean spaceBarPressed;

  public Laser() {
    super();

  }

  public Laser(int x, int y) {
    super(x, y, 10, 10, 10);
  }

  public Laser(int x, int y, int w, int h, int s) {
    super(x, y, w, h, s);
    try {
      URL url = getClass().getResource("SoldierBullet.png");
      ImageIcon icon = new ImageIcon(url);
      laserBlast = icon.getImage();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void draw(Graphics window) {
    window.drawImage(laserBlast, getX(), getY(), getWidth(), getHeight(), null);
  }

  public void move(String direction) {

    setX(getX() + getSpeed());
  }
}
