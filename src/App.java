import javax.swing.*;
import java.awt.*;

public class App {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bamboo Basket Login");
        frame.setSize(400, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Bamboo background color
        Color bambooColor = new Color(194, 164, 99);

        JPanel panel = new JPanel();
        panel.setBackground(bambooColor);
        panel.setLayout(null);

        JLabel title = new JLabel("Bamboo Basket");
        title.setBounds(100, 30, 200, 30);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setForeground(new Color(92, 61, 0));
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 100, 100, 25);
        panel.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(150, 100, 150, 25);
        panel.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 150, 100, 25);
        panel.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 150, 150, 25);
        panel.add(passField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(50, 220, 110, 35);
        loginButton.setBackground(new Color(139, 111, 42));
        loginButton.setForeground(Color.WHITE);
        panel.add(loginButton);

        JButton signupButton = new JButton("Sign Up");
        signupButton.setBounds(190, 220, 110, 35);
        signupButton.setBackground(new Color(181, 148, 79));
        panel.add(signupButton);

        frame.add(panel);
        frame.setVisible(true);
    }
}
