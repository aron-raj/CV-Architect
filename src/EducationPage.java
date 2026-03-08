import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class EducationPage {
	ExecuteStringQuery queryExecutor;
	JFrame frame;
	JScrollPane scroll;
	JPanel panel, panel1, panel2;
	JLabel degree, eduDate, eduInstitution;
	JTextField[] txtEducation, txtDYear, txtDInstitution;
	public String rid;
	public EducationPage(int id, String rid) {
		this.rid = rid;
		frame = new JFrame("Education Page");
		panel = new BackgroundPanel("C:\\hp\\workplace-with-computer-coffee-cup.jpg");
		panel.setLayout(new GridLayout(id*3 + 1, 2, 0, 10));
		panel1 = new JPanel(new FlowLayout());
		panel2 = new JPanel(new FlowLayout());
		panel1.setBackground(new Color(0, 0, 0, 0));
		panel2.setBackground(new Color(0, 0, 0, 0));
		txtEducation = new JTextField[id];
		txtDYear = new JTextField[id];
		txtDInstitution = new JTextField[id];
		for(int i = 0; i < id ; i++) {
			//JLabel label = new JLabel("Degree "+(i+1)+"Details", SwingConstants.CENTER);
			degree = new JLabel("Enter degree "+(i+1)+" name:", SwingConstants.CENTER);
			degree.setFont(new Font("Arial", Font.ITALIC, 25));
	        degree.setForeground(Color.WHITE);
	        eduDate = new JLabel("Enter your Degree year:", SwingConstants.CENTER);
	        eduDate.setFont(new Font("Arial", Font.ITALIC, 25));
	        eduDate.setForeground(Color.WHITE);
	        eduInstitution = new JLabel("Enter your Degree Institution:",SwingConstants.CENTER);
	        eduInstitution.setFont(new Font("Arial", Font.ITALIC, 25));
	        eduInstitution.setForeground(Color.WHITE);
	        
	        panel.add(degree);
	        txtEducation[i] = new JTextField();
	        panel.add(txtEducation[i]);
	        panel.add(eduDate);
	        txtDYear[i] = new JTextField();
	        panel.add(txtDYear[i]);
	        panel.add(eduInstitution);
	        txtDInstitution[i] = new JTextField();
	        panel.add(txtDInstitution[i]);
	        
		}
		
		JButton backButton = new JButton("Back");
		backButton.setPreferredSize(new Dimension(200, 50));
		backButton.setBackground(Color.BLACK);
		backButton.setForeground(Color.WHITE);
		panel1.add(backButton);
		panel.add(panel1);
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
            }
        });
		
		
		JButton submitButton = new JButton("Submit");
		submitButton.setPreferredSize(new Dimension(200, 50));
		submitButton.setBackground(Color.BLACK);
		submitButton.setForeground(Color.WHITE);
		panel2.add(submitButton);
		panel.add(panel2);
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                retrieveDetails(id);
            }
        });

		scroll = new JScrollPane(panel);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        //frame.add(panel);
        
        frame.add(scroll);
		frame.setSize(800, 600);
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		
	}
	
	 private void retrieveDetails(int id) {
		 if(validateDetails(id)) {
			 String insertSQL = "INSERT INTO educationDetails (id, degree_name, degree_year, institution_name) VALUES (?, ?, ?, ?)";
			 try (PreparedStatement preparedStatement = Server.startServer().prepareStatement(insertSQL)) {
			     for (int i = 0; i < txtEducation.length; i++) {
			         String degreeName = txtEducation[i].getText();
			         String degreeYear = txtDYear[i].getText();
			         String institutionName = txtDInstitution[i].getText();
			         int rrid = Integer.valueOf(rid);
			         preparedStatement.setInt(1, rrid);
			         preparedStatement.setString(2, degreeName);
			         preparedStatement.setString(3, degreeYear);
			         preparedStatement.setString(4, institutionName);
			         
			         // Execute the insert
			         preparedStatement.executeUpdate();
			         queryExecutor.executeQuery(insertSQL);
			         // Optional: Display the inserted details
			         System.out.println("Inserted Degree " + (i + 1) + ": " + degreeName + ", Year: " + degreeYear + ", Institution: " + institutionName);
			     }
			 } catch (SQLException e) {
			     e.printStackTrace();
			 }
			 frame.setVisible(false);
			 
		 }
		 
	 }
	 
	 private boolean validateDetails(int id) {
		    for (int i = 0; i < id; i++) {
		        String degreeName = txtEducation[i].getText().trim();
		        String degreeYearStr = txtDYear[i].getText().trim();
		        String institutionName = txtDInstitution[i].getText().trim();

		        // Check if degree name is empty
		        if (degreeName.isEmpty()) {
		            JOptionPane.showMessageDialog(frame, "Degree name cannot be empty for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		            return false;
		        }

		        // Check if degree year is a valid number
		        if (degreeYearStr.isEmpty()) {
		            JOptionPane.showMessageDialog(frame, "Degree year cannot be empty for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		            return false;
		        }
		        /*try {
		            int degreeYear = Integer.parseInt(degreeYearStr);
		            // Check if degree year is a reasonable value (e.g., not in the future)
		            if (degreeYear < 1900 || degreeYear > 2024) {
		                JOptionPane.showMessageDialog(frame, "Please enter a valid degree year for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		                return false;
		            }
		        } catch (NumberFormatException e) {
		            JOptionPane.showMessageDialog(frame, "Degree year must be a valid number for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		            return false;
		        }*/

		        // Check if institution name is empty
		        if (institutionName.isEmpty()) {
		            JOptionPane.showMessageDialog(frame, "Institution name cannot be empty for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		            return false;
		        }
		    }
		    return true; // All validations passed
		}

}
