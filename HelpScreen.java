import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HelpScreen extends JFrame {

    private JTextArea instructionsTextArea;
    private JButton exitButton;

    public HelpScreen() {
        setTitle("Instructions");
        setSize(1400, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);

        JLabel titleLabel = new JLabel("Instructions");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        instructionsTextArea = new JTextArea();
        instructionsTextArea.setFont(new Font("Arial", Font.PLAIN, 18));
        instructionsTextArea.setLineWrap(true);
        instructionsTextArea.setWrapStyleWord(true);
        instructionsTextArea.setText(
                "You are a soldier of earth. \nYour mission is to battle against the EVIL Zorg Invasion. \nUse A and D to move left and right \nUse W to jump \nUse [TBD] to shoot in the direction you're facing \nIf you get hit by enemy fire, you will lose health \nWhen you lose all of your health, you lose \nGood luck soldier, \nThe fate of the world rests in your hands...");

        exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Arial", Font.BOLD, 24));
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();
            }
        });

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        contentPanel.add(titleLabel, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(instructionsTextArea), BorderLayout.CENTER);
        contentPanel.add(exitButton, BorderLayout.SOUTH);

        add(contentPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HelpScreen helpScreen = new HelpScreen();
            helpScreen.setVisible(true);
        });
    }
}
