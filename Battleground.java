import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Battleground extends JFrame implements KeyListener, ActionListener {

  private Timer timer;
  private static final int INTERVAL = 10;
  private JLabel waveLabel;
  private JButton pauseButton;
  private boolean[] keys;
  private Soldier soldier;
  private Thread laserCheck;
  public Laser laser;

  public Battleground() {

    soldier = new Soldier(100, 500, 100, 100, 10);
    laser = new Laser(10, 10, 10, 10, 10);
    keys = new boolean[5];

    setTitle("Battleground");
    setSize(1400, 700);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.addKeyListener(this);

    JPanel panel = new JPanel();
    panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 5));
    panel.setLayout(new BorderLayout());
    add(panel);

    waveLabel = new JLabel("Wave: 1");
    waveLabel.setFont(new Font("Helvetica", Font.PLAIN, 16));
    waveLabel.setHorizontalAlignment(SwingConstants.CENTER);
    panel.add(waveLabel, BorderLayout.NORTH);

    pauseButton = new JButton("Pause");
    panel.add(pauseButton, BorderLayout.EAST);
    this.addKeyListener(this);
    timer = new Timer(INTERVAL, this);
    timer.start();
    setFocusable(true);
    requestFocus();
    
    JPanel backgroundPanel = new JPanel(new BorderLayout()) {
      @Override
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        try {
          Image battlegroundBackground = ImageIO.read(new File("Background.png"));
          g.drawImage(battlegroundBackground, 0, 0, getWidth(), getHeight(), this);

        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          Image battlegroundBorder = ImageIO.read(new File("ZorgGameGUI.png"));
          g.drawImage(battlegroundBorder, 0, 0, getWidth(), getHeight(), this);
        } catch (Exception e) {
          e.printStackTrace();
        }
        soldier.draw(g);
        laser.draw(g);
      }
    };

    panel.add(backgroundPanel, BorderLayout.CENTER);

    setUndecorated(true);
    setVisible(true);
  }

  public void pauseGame() {
    System.out.println("placeholder");

  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      new Battleground();
    });
  }

  public void actionPerformed(ActionEvent e) {
    if (keys[0])
      soldier.move("LEFT");
    if (keys[1])
      soldier.move("RIGHT");
    if (keys[2])
      soldier.move("UP");
    if (keys[3])
      laser.move("SHOOT");

    repaint();
  }

  public void keyPressed(KeyEvent e) {
    if (e.getKeyCode() == KeyEvent.VK_A) {
      keys[0] = true;
      repaint();
    }
    if (e.getKeyCode() == KeyEvent.VK_D) {
      keys[1] = true;
      repaint();
    }
    if (e.getKeyCode() == KeyEvent.VK_W) {
      keys[2] = true;
      repaint();
    }
    if (e.getKeyCode() == KeyEvent.VK_SPACE) {
      keys[3] = true;
      repaint();
    }

  }

  public void keyReleased(KeyEvent e) {
    if (e.getKeyCode() == KeyEvent.VK_A) {
      keys[0] = false;
      repaint();
    }
    if (e.getKeyCode() == KeyEvent.VK_D) {
      keys[1] = false;
      repaint();
    }
    if (e.getKeyCode() == KeyEvent.VK_W) {
      keys[2] = false;
      repaint();
    }
    if (e.getKeyCode() == KeyEvent.VK_SPACE) {
      keys[3] = false;
      repaint();
    }

  }

  public void keyTyped(KeyEvent e) {
    // nothing needed
  }

}
