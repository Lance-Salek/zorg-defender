import java.awt.*;
import java.net.URL;
import javax.swing.ImageIcon;
import java.util.*;

public class Soldier extends MovingThing {
  private Image soldierPic;
  private int jumpStrength;
  private static final int JUMP_INTERVAL = 10;
  private static final int weight = 2;
  private boolean isJumping;
  private Thread jumper;
  private int startingY;

  public Soldier() {
    this(10, 10, 10, 10, 10);
  }

  public Soldier(int x, int y) {
    this(x, y, 10, 10, 10);
  }

  public Soldier(int x, int y, int s) {
    this(x, y, s, 10, 10);
  }

  public Soldier(int x, int y, int w, int h, int s) {
    super(x, y, w, h, s);
    isJumping = false;
    jumpStrength = 30;
    jumper = null;
    try {
      URL url = getClass().getResource("Soldier.png");
      ImageIcon icon = new ImageIcon(url);
      soldierPic = icon.getImage();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void jump() {
    if (!isJumping) {
      startingY = getY();
      isJumping = true;
      jumper = new Thread(new JumpClass());
      jumper.start();
    }

  }

  private class JumpClass implements Runnable {
    @Override
    public void run() {
      do {

        setY(getY() - jumpStrength);
        jumpStrength -= weight;
        try {
          Thread.sleep(30);
        } catch (InterruptedException e) {
          e.printStackTrace();
        }
      } while (getY() < startingY);
      isJumping = false;
      jumpStrength = 30;
    }

  }

  public void move(String way) {
    if (way.equals("LEFT") && !(getX() < 0)) {
      setX(getX() - getSpeed());
    }
    if (way.equals("RIGHT") && !(getX() > 1400)) {
      setX(getX() + getSpeed());
    }
    if (way.equals("UP") && !(getY() < 0)) {
      jump();

    }
    if (way.equals("SHOOT")) {

    }

  }

  public void draw(Graphics window) {
    window.drawImage(soldierPic, getX(), getY(), getWidth(), getHeight(), null);
  }

}
