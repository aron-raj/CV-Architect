import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLIntegrityConstraintViolationException;

public class RegisterPage {
    private ExecuteLoginQuery queryExecutor;
    private JFrame registerFrame;
    private JPanel regPanel, panel1, panel2, panel3, panel4;
    private JLabel appLabel, regLabel, nameLabel, pinLabel, repinLabel, disclaimerLabel, emptyLabel;
    private JTextField nameField;
    private JPasswordField pinField, repinField;
    private JButton submitButton;

    public RegisterPage() {
        initializeComponents();
        setupFrame();
        addComponentsToPanel();
        registerFrame.setVisible(true);
        buttonListener();
    }

    private void initializeComponents() {
        queryExecutor = new ExecuteLoginQuery();
        registerFrame = new JFrame("Register Page");
        regPanel = new BackgroundPanel("C:\\hp\\top-view-desk-concept-with-gray-background (1).jpg");
        appLabel = new JLabel("Resume Builder", SwingConstants.CENTER);
        appLabel.setFont(new Font("Arial", Font.BOLD, 40));
        regLabel = new JLabel("Registration Page", SwingConstants.CENTER);
        regLabel.setFont(new Font("Arial", Font.BOLD, 35));
        nameLabel = new JLabel("Name:", SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.ITALIC, 25));
        pinLabel = new JLabel("Set Password:", SwingConstants.CENTER);
        pinLabel.setFont(new Font("Arial", Font.ITALIC, 25));
        repinLabel = new JLabel("Re-enter Password:", SwingConstants.CENTER);
        repinLabel.setFont(new Font("Arial", Font.ITALIC, 25));
        emptyLabel = new JLabel("");
        nameField = new JTextField();
        pinField = new JPasswordField();
        repinField = new JPasswordField();
        submitButton = new JButton("Submit");
        submitButton.setPreferredSize(new Dimension(150, 50));
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.WHITE);
        disclaimerLabel = new JLabel("", SwingConstants.CENTER);
        panel1 = new JPanel();
        panel2 = new JPanel();
        panel3 = new JPanel();
        panel4 = new JPanel();
    }

    private void setupFrame() {
        registerFrame.setSize(1550, 1050);
        registerFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        regPanel.setLayout(new GridLayout(9, 1, 0, 10));
        panel1.setLayout(new GridLayout(1,2));
        panel2.setLayout(new GridLayout(1,2));
        panel3.setLayout(new GridLayout(1,2));
        panel4.setLayout(new FlowLayout());
        regPanel.setBackground(Color.BLACK);
        panel1.setBackground(new Color(0, 0, 0, 0));
        panel2.setBackground(new Color(0, 0, 0, 0));
        panel3.setBackground(new Color(0, 0, 0, 0));
        panel4.setBackground(new Color(0, 0, 0, 0));
        setLabelColors(Color.BLACK, Color.RED);
        registerFrame.add(regPanel);
    }

    private void setLabelColors(Color labelColor, Color disclaimerColor) {
        appLabel.setForeground(labelColor);
        regLabel.setForeground(labelColor);
        nameLabel.setForeground(labelColor);
        pinLabel.setForeground(labelColor);
        repinLabel.setForeground(labelColor);
        disclaimerLabel.setForeground(disclaimerColor);
    }

    private void addComponentsToPanel() {
        regPanel.add(appLabel);
        regPanel.add(regLabel);
        regPanel.add(emptyLabel);
        panel1.add(nameLabel);
        panel1.add(nameField);
        regPanel.add(panel1);
        panel2.add(pinLabel);
        panel2.add(pinField);
        regPanel.add(panel2);
        panel3.add(repinLabel);
        panel3.add(repinField);
        regPanel.add(panel3);
        regPanel.add(disclaimerLabel);
        panel4.add(submitButton);
        regPanel.add(panel4);
        registerFrame.setLocationRelativeTo(null);
    }

    private void buttonListener() {
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleSubmission();
            }
        });
    }

    private void handleSubmission()  {
        submitButton.setEnabled(false);
        String nameResult = nameField.getText();
        String pinResult = String.valueOf(pinField.getPassword());
        String repinResult = String.valueOf(repinField.getPassword());

        if (nameResult.isEmpty() || pinResult.isEmpty()) {
            disclaimerLabel.setText("Please fill in all fields.");
        } else if (!pinResult.equals(repinResult)) {
            disclaimerLabel.setText("Passwords do not match.");
        } else {
            try {
            	String sqlInsert = "INSERT INTO logindetails (name, password) VALUES (?, ?);";
            	queryExecutor.executeQuery(sqlInsert, nameResult, pinResult);
				
				registerFrame.setVisible(false);
				
				
            	
                
            } catch (Exception ex) {
                disclaimerLabel.setText("Error during registration: " + ex.getMessage());
            }
        }
        submitButton.setEnabled(true);
    }
}
