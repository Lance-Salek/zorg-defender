import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu extends JFrame {
    private JButton startButton;
    private JButton helpButton;

    public MainMenu() {
        startButton = new JButton("Start");
        helpButton = new JButton("Help");

        
        JLabel titleLabel = new JLabel("Zorg Defender");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(Color.GREEN);

        Font buttonFont = new Font("Arial", Font.BOLD, 24); 
        startButton.setFont(buttonFont);
        helpButton.setFont(buttonFont);

      startButton.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
                setVisible(false);
              Battleground screen = new Battleground();
            
              
          }
      });

        helpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                HelpScreen helpScreen = new HelpScreen();
                helpScreen.setVisible(true);
            }
        });

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        buttonPanel.add(titleLabel);
        buttonPanel.add(startButton);
        buttonPanel.add(helpButton);

        JPanel container = new JPanel(new BorderLayout());
        container.add(buttonPanel, BorderLayout.CENTER);
        container.setBorder(BorderFactory.createEmptyBorder(250, 250, 250, 250));

        add(container);

        setTitle("Main Menu");
        setSize(1400, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setVisible(true);
    }


}