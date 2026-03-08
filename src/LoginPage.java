import javax.swing.*;


import java.awt.font.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class LoginPage {
    JFrame loginFrame;
    BackgroundPanel loginPanel;
    JLabel welcomeLabel;
    JRadioButton checkBox1;
    JRadioButton checkBox2;
    JButton submitButton;
    ButtonGroup group;

    public LoginPage() {
        // OBJECTS CREATIONS
        loginFrame = new JFrame();
        loginPanel = new BackgroundPanel("C:\\hp\\flat-lay-paper-mockup-workspace.jpg");
        welcomeLabel = new JLabel("WELCOME TO RESUME BUILDER", SwingConstants.CENTER);
        
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 40));
        welcomeLabel.setForeground(Color.BLACK);
        
        checkBox1 = new JRadioButton("New User");
        checkBox2 = new JRadioButton("Registered User");
        submitButton = new JButton("Submit");
        group = new ButtonGroup();

        // Login Frame description
        loginFrame.setTitle("Resume Builder");
        loginFrame.setSize(1550, 1050);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setBackground(Color.BLACK);
        
        // Set background and foreground colors for radio buttons
        checkBox1.setBackground(Color.BLACK);
        checkBox1.setForeground(Color.WHITE);
        checkBox2.setBackground(Color.BLACK);
        checkBox2.setForeground(Color.WHITE);
        submitButton.setPreferredSize(new Dimension(150, 50)); // Adjust size here
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.WHITE);
        // Login panel Description
        loginPanel.setLayout(new GridLayout(4, 1)); // 4 rows, 1 column
        
        // Add welcome label
        loginPanel.add(welcomeLabel);

        // Create a panel for the radio buttons with FlowLayout to center them
        JPanel radioPanel1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        radioPanel1.setBackground(new Color(0, 0, 0, 0));
        JPanel radioPanel2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        radioPanel2.setBackground(new Color(0, 0, 0, 0));
        group.add(checkBox1);
        group.add(checkBox2);
        radioPanel1.add(checkBox1);
        radioPanel2.add(checkBox2);
        loginPanel.add(radioPanel1);
        loginPanel.add(radioPanel2);// Add the radio panel to the main panel

        // Create a separate panel for the button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(0, 0, 0, 0));
        buttonPanel.add(submitButton); // Add the button to the button panel

        loginPanel.add(buttonPanel); // Add button panel to the main panel
        loginFrame.add(loginPanel);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
        buttonListener();
    }

    public void buttonListener() {
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (checkBox1.isSelected()) {
                    RegisterPage registerPage = new RegisterPage();
                    loginFrame.setVisible(false);

                } else if (checkBox2.isSelected()) {
                    LoginPage2 loginPage = new LoginPage2();
                    loginFrame.setVisible(false);
                    
                }
            }
        });
    }

    public static void main(String[] args) {
        LoginPage loginPage = new LoginPage();
        
        Server server = new Server();
    }
}
