import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class WorkPage {
	ExecuteStringQuery queryExecutor;
	public String rid;
	JFrame frame;
	JScrollPane scroll;
	JPanel panel, panel1, panel2;
	JLabel degree, eduDate, eduInstitution, eduDesc;
	JTextField[] txtjobTitle, txtWorkYear, txtWorkCompany;
	public WorkPage(int id, String rid) {
		this.rid = rid;
		frame = new JFrame("Work Page");
		panel = new BackgroundPanel("C:\\hp\\flat-lay-desk-with-paper-coffee-cup flip.jpg");
		panel.setLayout(new GridLayout(id*3 + 1, 2, 0, 10));
		panel1 = new JPanel(new FlowLayout());
		panel2 = new JPanel(new FlowLayout());
		panel1.setBackground(new Color(0, 0, 0, 0));
		panel2.setBackground(new Color(0, 0, 0, 0));
		txtjobTitle = new JTextField[id];
		txtWorkYear = new JTextField[id];
		txtWorkCompany = new JTextField[id];
		for(int i = 0; i < id ; i++) {
			//JLabel label = new JLabel("Degree "+(i+1)+"Details", SwingConstants.CENTER);
			degree = new JLabel("Enter Job "+(i+1)+" Title:", SwingConstants.CENTER);
			degree.setFont(new Font("Arial", Font.ITALIC, 25));
	        degree.setForeground(Color.BLACK);
	        eduDate = new JLabel("Enter work span year:", SwingConstants.CENTER);
	        eduDate.setFont(new Font("Arial", Font.ITALIC, 25));
	        eduDate.setForeground(Color.BLACK);
	        eduInstitution = new JLabel("Enter Company Name:",SwingConstants.CENTER);
	        eduInstitution.setFont(new Font("Arial", Font.ITALIC, 25));
	        eduInstitution.setForeground(Color.BLACK);
	        
	        panel.add(degree);
	        txtjobTitle[i] = new JTextField();
	        panel.add(txtjobTitle[i]);
	        panel.add(eduDate);
	        txtWorkYear[i] = new JTextField();
	        panel.add(txtWorkYear[i]);
	        panel.add(eduInstitution);
	        txtWorkCompany[i] = new JTextField();
	        panel.add(txtWorkCompany[i]);
	        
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
			 String insertSQL = "INSERT INTO workDetails (id, job_title, work_year, company_name) VALUES (?, ?, ?, ?)";
			 try (PreparedStatement preparedStatement = Server.startServer().prepareStatement(insertSQL)) {
			     for (int i = 0; i < txtjobTitle.length; i++) {
			         String degreeName = txtjobTitle[i].getText();
			         String degreeYear = txtWorkYear[i].getText();
			         String institutionName = txtWorkCompany[i].getText();
			         int rrid =  Integer.valueOf(rid);
			         preparedStatement.setInt(1, rrid);
			         preparedStatement.setString(2, degreeName);
			         preparedStatement.setString(3, degreeYear);
			         preparedStatement.setString(4, institutionName);
			         
			         // Execute the insert
			         preparedStatement.executeUpdate();
			         queryExecutor.executeQuery(insertSQL);
			         // Optional: Display the inserted details
			         System.out.println("Inserted Degree " + (i + 1) + ": " + degreeName + ", Year: " + degreeYear + ", Institution: " + institutionName);
			         frame.setVisible(false);
			     }
			 } catch (SQLException e) {
			     e.printStackTrace();
			 }
			 
		 }
		 
	    }
	 private boolean validateDetails(int id) {
		    for (int i = 0; i < id; i++) {
		        String jobTitle = txtjobTitle[i].getText().trim();
		        String workYearStr = txtWorkYear[i].getText().trim();
		        String companyName = txtWorkCompany[i].getText().trim();

		        // Check if job title is empty
		        if (jobTitle.isEmpty()) {
		            JOptionPane.showMessageDialog(frame, "Job title cannot be empty for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		            return false;
		        }

		        // Check if work year is a valid number
		        if (workYearStr.isEmpty()) {
		            JOptionPane.showMessageDialog(frame, "Work year cannot be empty for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		            return false;
		        }
		        /*try {
		            int workYear = Integer.parseInt(workYearStr);
		            // Check if work year is a reasonable value (e.g., not in the future)
		            if (workYear < 1900 || workYear > 2024) {
		                JOptionPane.showMessageDialog(frame, "Please enter a valid work year for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		                return false;
		            }
		        } catch (NumberFormatException e) {
		            JOptionPane.showMessageDialog(frame, "Work year must be a valid number for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		            return false;
		        }*/

		        // Check if company name is empty
		        if (companyName.isEmpty()) {
		            JOptionPane.showMessageDialog(frame, "Company name cannot be empty for entry " + (i + 1), "Validation Error", JOptionPane.ERROR_MESSAGE);
		            return false;
		        }
		    }
		    return true; // All validations passed
		}

}
