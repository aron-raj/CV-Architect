import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;

public class LoginPage2 {
    private ArrayList<String> nameArray;
    private ArrayList<String> passwordArray;
    private ArrayList<String> idArray;
    private ExecuteLoginQuery queryExecutor;
    private JFrame loginPage1;
    private JTextField nameField;
    private JPasswordField passwordField;
    private JButton submitButton;
    private JLabel disclaimerLabel, nameLabel, passwordLabel;
    private JPanel loginPage,panel1, panel2, panel3;
    private boolean isLoggedIn = false;

    public LoginPage2() {
        initializeComponents();
        setupUI();
        buttonListener();
        loginPage1.setVisible(true);
    }

    private void initializeComponents() {
        queryExecutor = new ExecuteLoginQuery();
        loginPage1 = new JFrame("Login Page");
        loginPage = new BackgroundPanel("C:\\hp\\clipboard-with-ribbons-candles.jpg");
        nameField = new JTextField(30);
        passwordField = new JPasswordField(30);
        submitButton = new JButton("Submit");
        disclaimerLabel = new JLabel("", SwingConstants.CENTER);
        panel1 = new JPanel(new GridLayout(1,2));
        panel2 = new JPanel(new GridLayout(1,2));
        panel3 = new JPanel(new FlowLayout());
    }

    private void setupUI() {
        loginPage1.setSize(1550, 1050);
        loginPage1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginPage.setLayout(new GridLayout(8, 1, 0, 10));
        loginPage1.getContentPane().setBackground(Color.BLACK);
        panel1.setBackground(new Color(0, 0, 0, 0));
        panel2.setBackground(new Color(0, 0, 0, 0));
        panel3.setBackground(new Color(0, 0, 0, 0));

        JLabel appLabel = new JLabel("Resume Builder", SwingConstants.CENTER);
        appLabel.setFont(new Font("Arial", Font.BOLD, 45));
        JLabel loginLabel = new JLabel("Login Page", SwingConstants.CENTER);
        loginLabel.setFont(new Font("Arial", Font.BOLD, 35));
        nameLabel = new JLabel("Name", SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.ITALIC, 25));
        passwordLabel = new JLabel("Password", SwingConstants.CENTER);
        passwordLabel.setFont(new Font("Arial", Font.ITALIC, 25));
        
        appLabel.setForeground(Color.BLACK);
        loginLabel.setForeground(Color.BLACK);
        nameLabel.setForeground(Color.BLACK);
        passwordLabel.setForeground(Color.BLACK);
        disclaimerLabel.setForeground(Color.RED);
        
        submitButton.setPreferredSize(new Dimension(150, 50));
        submitButton.setBackground(Color.black);
        submitButton.setForeground(Color.WHITE);
        loginPage.add(appLabel);
        loginPage.add(loginLabel);
        panel1.add(nameLabel);
        panel1.add(nameField);
        loginPage.add(panel1);
        panel2.add(passwordLabel);
        panel2.add(passwordField);
        loginPage.add(panel2);
        loginPage.add(disclaimerLabel);
        panel3.add(submitButton);
        loginPage.add(panel3);
        loginPage1.add(loginPage);
        loginPage1.setLocationRelativeTo(null);
    }

    private void buttonListener() {
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (isLoggedIn) return;
                submitButton.setEnabled(false);
                String name = nameField.getText();
                char[] password = passwordField.getPassword();

                if (name.isEmpty() || password.length == 0) {
                    disclaimerLabel.setText("Please fill in all fields.");
                } else {
                    String sqlSelect = "SELECT * FROM logindetails WHERE name = ? AND password = ?;";
                    queryExecutor.executeQuery(sqlSelect, name, String.valueOf(password));

                    nameArray = queryExecutor.getNameArray();
                    passwordArray = queryExecutor.getPasswordArray();
                    idArray = queryExecutor.getIDArray();

                    if (!nameArray.isEmpty()) {
                        isLoggedIn = true;
                        loginPage1.setVisible(false);
                        System.out.println(idArray.get(0));
                        new HomePage(idArray.get(0));
                        // Assume there's a constructor that takes userId
                    } else {
                        disclaimerLabel.setText("Invalid username or password.");
                        passwordField.setText(""); // Clear the password field for security
                    }
                }
                submitButton.setEnabled(true);
            }
        });
    }
}
