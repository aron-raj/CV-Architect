import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class HomePage {
	JFrame frame ;
	JPanel panel ;
    JPanel panel1;
    JPanel panel2 ;
    JPanel panel3 ;
    JPanel panel4 ;
    JPanel panel5;
    JLabel welcomeLabel ;
    JButton addButton ;
    JButton updateButton ;
    JButton removeButton ;
    JButton logoutButton ;
    JButton deleteButton ;
    static boolean user_bool = GeneratePDF.getBool();
    public String id;
    ResumeDetails resume;
	public HomePage(String userId) {
		
		id = userId;
		System.out.println(id);
		frame = new JFrame("Home Page");
		frame.setSize(1550, 1050);
		panel = new BackgroundPanel("C:\\hp\\flat-lay-concept-clipboard.jpg");
		panel.setLayout(new GridLayout(5, 1));
        panel1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel1.setBackground(new Color(0, 0, 0, 0));
        panel2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel2.setBackground(new Color(0, 0, 0, 0));
        panel3 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel3.setBackground(new Color(0, 0, 0, 0));
        panel4 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel4.setBackground(new Color(0, 0, 0, 0));
        panel5 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel5.setBackground(new Color(0, 0, 0, 0));

        welcomeLabel = new JLabel("Resume Builder", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 65));
        welcomeLabel.setForeground(Color.BLACK);
        panel.add(welcomeLabel);
        addButton = new JButton("Add details");
    	addButton.setPreferredSize(new Dimension(200, 50));
    	addButton.setBackground(Color.BLACK);
        addButton.setForeground(Color.WHITE);
    	updateButton = new JButton("Update Details");
    	updateButton.setPreferredSize(new Dimension(200, 50));
    	updateButton.setBackground(Color.BLACK);
        updateButton.setForeground(Color.WHITE);
    	deleteButton = new JButton("Remove Resume");
    	deleteButton.setPreferredSize(new Dimension(200, 50));
    	deleteButton.setBackground(Color.BLACK);
        deleteButton.setForeground(Color.WHITE);
        try {
        	String query = "SELECT * FROM resumeDetails WHERE id = " + id;
        	System.out.println(id);
            ExecuteStringQuery.executeQuery(query);
            
            this.resume = ExecuteStringQuery.getResumeDetails();
            //displayDetails();
        	if(resume.name == null) {
            	
            }else {
            	panel1.add(updateButton);
            	
            }
            	
            
        }catch(NullPointerException e3) {
        	panel1.add(addButton);
        	e3.printStackTrace();
        }
        
        removeButton = new JButton("Show Resume");
        removeButton.setPreferredSize(new Dimension(200, 50));
        removeButton.setBackground(Color.BLACK);
        removeButton.setForeground(Color.WHITE);
        logoutButton = new JButton("Logout");
        logoutButton.setPreferredSize(new Dimension(200, 50));
        logoutButton.setBackground(Color.BLACK);
        logoutButton.setForeground(Color.WHITE);
        
        panel5.add(deleteButton);
        panel3.add(removeButton);
        panel4.add(logoutButton);
        
        panel.add(panel1);
        panel.add(panel3);
        panel.add(panel5);
        panel.add(panel4);
        frame.setLocationRelativeTo(null);
        frame.add(panel);
        frame.setVisible(true);
        
        addButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		AddResumePage page = new AddResumePage(id);
        		frame.setVisible(false);
        	}
        });
        
        updateButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		try {
        			String query = "SELECT * FROM resumeDetails WHERE id = " + id;
                    ExecuteStringQuery.executeQuery(query);
            		ExecuteStringQuery.updateFunction(id);
            		frame.setVisible(false);
        		}catch(NullPointerException e2) {
        			e2.printStackTrace();
        			JOptionPane.showMessageDialog(null, "First Add a Resume.");
        		}
        		
        	}
        });
        
        removeButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		try{
        			String query = "SELECT * FROM resumeDetails WHERE id = " + id;
                    ExecuteStringQuery.executeQuery(query);
                    ExecuteStringQuery.PDFReaderFunction(id);
        		}catch(NullPointerException e1) {
        			e1.printStackTrace();
        			JOptionPane.showMessageDialog(null, "First Add a Resume.");
        		}
        		
        	}
        });
        
        logoutButton.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
        		frame.setVisible(false);
        		ExecuteStringQuery.makeResumeEmpty();
        		LoginPage page = new LoginPage();
        	}
        });
        
        deleteButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		try {
        			if(!resume.name.isEmpty()) {
        				String query1 = "DELETE FROM resumeDetails WHERE id = " + id;
            			String query2 = "DELETE FROM educationDetails WHERE id = " + id;
            			String query3 = "DELETE FROM workDetails WHERE id = " + id;
            			
            			ExecuteStringQuery.executeQuery(query1);
            			ExecuteStringQuery.executeQuery(query2);
            			ExecuteStringQuery.executeQuery(query3);
            			
            			ExecuteStringQuery.makeResumeEmpty();
            			
            			frame.setVisible(false);
            			HomePage page = new HomePage(id);
        			}
                    
        			
        			
        		}catch(NullPointerException e2) {
        			e2.printStackTrace();
        			JOptionPane.showMessageDialog(null, "First add a Resume.");
        		}
        	}
        });
        
	}
	/*public void displayDetails() {
		System.out.println(resume.name);
		System.out.println(resume.age);
		System.out.println(resume.address);
		System.out.println(resume.certifications);
		System.out.println(resume.dob);
		System.out.println(resume.email);
		System.out.println(resume.fileName);
		System.out.println(resume.hobbies);
		System.out.println(resume.hscInstitution);
		System.out.println(resume.hscMark);
		System.out.println(resume.id);
		System.out.println(resume.jobCount);
		System.out.println(resume.languagesSpoken);
		System.out.println(resume.linkedIn);
		System.out.println(resume.objective);
		System.out.println(resume.phoneNumber);
		System.out.println(resume.projects);
		System.out.println(resume.publications);
		System.out.println(resume.softSkills);
		System.out.println(resume.sslcInstitution);
		System.out.println(resume.sslcMark);
		System.out.println(resume.sslcYear);
		System.out.println(resume.techSkills);
		System.out.println(resume.volunteerExperience);
		
	}*/
}
	