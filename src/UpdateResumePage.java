import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.regex.Pattern;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class UpdateResumePage {
	ResumeDetails resume;
	JFrame frame;
	ExecuteStringQuery queryExecutor;
	public int rid;
	JLabel name, file_name, phoneNo, age, dob, email, address, objective, linkedIn, degree, eduDate, eduInstitution, jobTitle, comNames, jobDesc, empDates, techSkills, softSkills, certifications, projects, volExperience, languageSpoken, Hobbies, publications;
	JTextField txtName;
	JTextField txtAge;
	JTextField txtLanguages;
	JTextField txtAddress;
	JTextField txtPhone;
	JTextField txtEmail;
    JTextField txtEducation;
	JTextField txttechSkills;
	JTextField txtsoftSkills;
	JTextField txtPublications, txtJobTitle, txtcomName;
	JTextField txtProjects, txtCertifications, txtWYear, txtDYear, txtDInstitution;
	JTextField txtjobDesc,  txtLinkedIn, txtHobbies, txtVExp;
	JTextArea txtObjective;
	FileInputStream is;
	JTextField fileName;
	JFileChooser ch;
	File f;
	BufferedImage bi;
	static boolean image = false;
	java.awt.Image img;
	byte[] imageBytes;
	JLabel sslcMark, sslcInstitution, sslcYear, hscMark, hscInstitution, hscYear; 
	JTextField txthscMark, txthscInstitution, txthscYear, txtsslcMark, txtsslcInstitution, txtsslcYear; 
	JScrollPane scroll;
	JPanel panel;
	Integer[] date = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31};
	Integer[] year = {1960, 1961, 1962, 1963, 1964, 1965, 1966, 1967, 1968, 1969, 1970, 1971, 1972, 1973, 1974, 1975, 1976, 1977, 1978, 1979, 1980, 1981, 1982, 1983, 1984, 1985, 1986, 1987, 1988, 1989, 1990, 1991, 1992, 1993, 1994, 1995, 1996, 1997, 1998, 1999, 2000, 2001, 2002, 2003, 2004, 2005, 2006, 2007, 2008, 2009, 2010, 2011, 2012, 2013, 2014, 2015, 2016, 2017, 2018, 2019, 2020, 2021, 2022, 2023, 2024};
	String[] month = { "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
	JComboBox dateBox ;
	JComboBox yearBox;
	JComboBox monthBox;
	JButton eduButton, workButton, btnUploadImage, btnSubmit, backButton;
	
	public UpdateResumePage(String userId, ResumeDetails resume) {
		this.resume = resume;
		rid = Integer.valueOf(userId);
		frame = new JFrame();
		frame.setTitle("Resume Generator");
        
		frame.setSize(1550, 1000); // Adjusted height for additional fields
        panel = new BackgroundPanel("C:\\hp\\flat-lay-desk-with-paper-coffee-cup flip.jpg");
        panel.setLayout(new GridLayout(26, 2, 0, 10));
        JPanel panel1 = new JPanel(new GridLayout(1, 3));// Adjusted for more input fields
        JPanel panel2 = new JPanel(new GridLayout(1, 2));
        JPanel panel3 = new JPanel(new GridLayout(1, 2));
        
        dateBox = new JComboBox<>(date);
        yearBox = new JComboBox<>(year);
        monthBox = new JComboBox<>(month);
        
        
        name = new JLabel("Enter your name*:", SwingConstants.CENTER);
        name.setFont(new Font("Arial", Font.BOLD, 20));
        txtName = new JTextField();
        age = new JLabel("Enter your Age*:", SwingConstants.CENTER);
        age.setFont(new Font("Arial", Font.BOLD, 20));
        txtAge = new JTextField();
        phoneNo = new JLabel("Enter your phone Number*:", SwingConstants.CENTER);
        phoneNo.setFont(new Font("Arial", Font.BOLD, 20));
        txtPhone = new JTextField();
        email = new JLabel("Enter your Email Address*:", SwingConstants.CENTER);
        email.setFont(new Font("Arial", Font.BOLD, 20));
        txtEmail = new JTextField();
        address = new JLabel("Enter your residential Address*:", SwingConstants.CENTER);
        address.setFont(new Font("Arial", Font.BOLD, 20));
        txtAddress = new JTextField();
        objective = new JLabel("Enter your career objective*:", SwingConstants.CENTER);
        objective.setFont(new Font("Arial", Font.BOLD, 20));
        txtObjective = new JTextArea();
        linkedIn = new JLabel("Enter your linkedIn profile*:", SwingConstants.CENTER);
        linkedIn.setFont(new Font("Arial", Font.BOLD, 20));
        txtLinkedIn = new JTextField();
        degree = new JLabel("Enter Number of degree completed*:", SwingConstants.CENTER);
        degree.setFont(new Font("Arial", Font.BOLD, 20));
        txtEducation = new JTextField();
        
        
        sslcMark = new JLabel("Enter your SSLC Mark*:", SwingConstants.CENTER);
        sslcMark.setFont(new Font("Arial", Font.BOLD, 20));
        txtsslcMark = new JTextField();
        sslcInstitution = new JLabel("Enter your SSLC Institution*:",SwingConstants.CENTER);
        sslcInstitution.setFont(new Font("Arial", Font.BOLD, 20));
        txtsslcInstitution = new JTextField();
        sslcYear = new JLabel("Enter your SSLC year*:", SwingConstants.CENTER);
        sslcYear.setFont(new Font("Arial", Font.BOLD, 20));
        txtsslcYear = new JTextField();
        hscMark = new JLabel("Enter your HSC Mark*:", SwingConstants.CENTER);
        hscMark.setFont(new Font("Arial", Font.BOLD, 20));
        txthscMark = new JTextField();
        hscInstitution = new JLabel("Enter your HSC Institution*:", SwingConstants.CENTER);
        hscInstitution.setFont(new Font("Arial", Font.BOLD, 20));
        txthscInstitution = new JTextField(); 
        hscYear = new JLabel("Enter your HSC year*:", SwingConstants.CENTER);
        hscYear.setFont(new Font("Arial", Font.BOLD, 20));
        txthscYear = new JTextField();
        
        
        jobTitle = new JLabel("Enter Number of jobs worked:", SwingConstants.CENTER);
        jobTitle.setFont(new Font("Arial", Font.BOLD, 20));
        txtJobTitle = new JTextField();
        
        techSkills = new JLabel("Enter your Technical Skills:", SwingConstants.CENTER);
        techSkills.setFont(new Font("Arial", Font.BOLD, 20));
        txttechSkills = new JTextField();
        softSkills = new JLabel("Enter your Soft Skills", SwingConstants.CENTER);
        softSkills.setFont(new Font("Arial", Font.BOLD, 20));
        txtsoftSkills = new JTextField();
        certifications = new JLabel("Enter your certifications:", SwingConstants.CENTER);
        certifications.setFont(new Font("Arial", Font.BOLD, 20));
        txtCertifications = new JTextField();
        projects = new JLabel("Enter your project Details:", SwingConstants.CENTER);
        projects.setFont(new Font("Arial", Font.BOLD, 20));
        txtProjects = new JTextField();
        volExperience = new JLabel("Enter your Volunteer Experience:", SwingConstants.CENTER);
        volExperience.setFont(new Font("Arial", Font.BOLD, 20));
        txtVExp = new JTextField();
        languageSpoken = new JLabel("Enter Languages Known:", SwingConstants.CENTER);
        languageSpoken.setFont(new Font("Arial", Font.BOLD, 20));
        txtLanguages = new JTextField();
        Hobbies = new JLabel("Enter your hobbies:", SwingConstants.CENTER);
        Hobbies.setFont(new Font("Arial", Font.BOLD, 20));
        txtHobbies = new JTextField();
        publications = new JLabel("Enter your Publications", SwingConstants.CENTER);
        publications.setFont(new Font("Arial", Font.BOLD, 20));
        txtPublications = new JTextField();
        file_name = new JLabel("Enter your File Name:", SwingConstants.CENTER);
        fileName = new JTextField();
        dob = new JLabel("Enter your Date of Birth:", SwingConstants.CENTER);
        dob.setFont(new Font("Arial", Font.BOLD, 20));
        name.setForeground(Color.BLACK);
        phoneNo.setForeground(Color.BLACK);
        age.setForeground(Color.BLACK);
        dob.setForeground(Color.BLACK);
        email.setForeground(Color.BLACK);
        address.setForeground(Color.BLACK);
        objective.setForeground(Color.BLACK);
        linkedIn.setForeground(Color.BLACK);
        degree.setForeground(Color.BLACK);
        sslcMark.setForeground(Color.BLACK);
        sslcInstitution.setForeground(Color.BLACK);
        sslcYear.setForeground(Color.BLACK);
        jobTitle.setForeground(Color.BLACK);
        hscYear.setForeground(Color.BLACK);
        hscMark.setForeground(Color.BLACK);
        hscInstitution.setForeground(Color.BLACK);
        techSkills.setForeground(Color.BLACK);
        softSkills.setForeground(Color.BLACK);
        certifications.setForeground(Color.BLACK);
        projects.setForeground(Color.BLACK);
        volExperience.setForeground(Color.BLACK);
        languageSpoken.setForeground(Color.BLACK);
        Hobbies.setForeground(Color.BLACK);
        publications.setForeground(Color.BLACK);
        file_name.setForeground(Color.BLACK);
        eduButton = new JButton("ADD");
        eduButton.setBackground(Color.BLACK);
        eduButton.setForeground(Color.WHITE);
        workButton  = new JButton("ADD");
        workButton.setBackground(Color.BLACK);
        workButton.setForeground(Color.WHITE);
        
        
        panel.setBackground(Color.BLACK);
        panel.add(name);
        panel.add(txtName);
        panel.add(age);
        panel.add(txtAge);
        panel.add(phoneNo);
        panel.add(txtPhone);
        panel.add(dob);
        panel1.add(dateBox);
        panel1.add(yearBox);
        panel1.add(monthBox);
        panel.add(panel1);
        panel.add(email);
        panel.add(txtEmail);
        panel.add(address);
        panel.add(txtAddress);
        panel.add(objective);
        panel.add(txtObjective);
        panel.add(linkedIn);
        panel.add(txtLinkedIn);
        panel.add(sslcMark);
        panel.add(txtsslcMark);
        panel.add(sslcInstitution);
        panel.add(txtsslcInstitution);
        panel.add(sslcYear);
        panel.add(txtsslcYear);
        
        panel.add(hscMark);
        panel.add(txthscMark);
        panel.add(hscInstitution);
        panel.add(txthscInstitution);
        panel.add(hscYear);
        panel.add(txthscYear);
        
        panel.add(degree);
        panel2.add(txtEducation);
        panel2.add(eduButton);
        
        panel.add(panel2);
        panel.add(jobTitle);
        panel3.add(txtJobTitle);
        panel3.add(workButton);
        panel.add(panel3);
        
        panel.add(techSkills);
        panel.add(txttechSkills);
        panel.add(softSkills);
        panel.add(txtsoftSkills);
        panel.add(certifications);
        panel.add(txtCertifications);
        panel.add(projects);
        panel.add(txtProjects);
        panel.add(volExperience);
        panel.add(txtVExp);
        panel.add(languageSpoken);
        panel.add(txtLanguages);
        panel.add(Hobbies);
        panel.add(txtHobbies);
        panel.add(publications);
        panel.add(txtPublications);

        // Create and add a button to upload a picture
        btnUploadImage = new JButton("Update Picture");
        btnUploadImage.setBackground(Color.BLACK);
        btnUploadImage.setForeground(Color.WHITE);
        panel.add(btnUploadImage);

        // Create and add the Submit button
        btnSubmit = new JButton("Update & Generate Resume");
        btnSubmit.setBackground(Color.BLACK);
        btnSubmit.setForeground(Color.WHITE);
        panel.add(btnSubmit);
        
        backButton = new JButton("Back");
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.WHITE);
        panel.add(backButton);
        
        scroll = new JScrollPane(panel);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        //frame.add(panel);
        frame.add(scroll);
        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setText();
        wakeButtons();
        
	}
	public void setText() {
		    txtName.setText(resume.name);
		    txtAge.setText(resume.age);
		    txtPhone.setText(resume.phoneNumber);
		    txtEmail.setText(resume.email);
		    txtAddress.setText(resume.address);
		    txtLinkedIn.setText(resume.linkedIn);
		    txtObjective.setText(resume.objective);
		    
		    // Setting educational details
		    txtsslcMark.setText(resume.sslcMark);
		    txtsslcInstitution.setText(resume.sslcInstitution);
		    txtsslcYear.setText(resume.sslcYear);
		    txthscMark.setText(resume.hscMark);
		    txthscInstitution.setText(resume.hscInstitution);
		    txthscYear.setText(resume.hscYear);
		    txtEducation.setText(resume.degreeCount);
		    // Setting job and skills details
		    txtJobTitle.setText(resume.jobCount); // Assuming this is the job count
		    txttechSkills.setText(resume.techSkills);
		    txtsoftSkills.setText(resume.softSkills);
		    txtCertifications.setText(resume.certifications);
		    txtProjects.setText(resume.projects);
		    txtVExp.setText(resume.volunteerExperience);
		    txtLanguages.setText(resume.languagesSpoken);
		    txtHobbies.setText(resume.hobbies);
		    txtPublications.setText(resume.publications);
		    fileName.setText(resume.fileName);
		    
		    // Setting date of birth (if you want to handle it separately)
		    // Assuming you have logic to convert resume.dob to the respective date, month, year
		    if (resume.dob != null) {
		        String[] dobParts = resume.dob.split("-"); // Assuming the format is YYYY-MM-DD
		        if (dobParts.length == 3) {
		            yearBox.setSelectedItem(Integer.parseInt(dobParts[0]));
		            monthBox.setSelectedItem(dobParts[1]); // Convert month to int if needed
		            dateBox.setSelectedItem(Integer.parseInt(dobParts[2]));
		        }
		    }
		

		
		
	}
	public void updateResumeInDatabase() {
	    String updateQuery = "UPDATE ResumeDetails SET "
	            + "name = ?, "
	            + "age = ?, "
	            + "phone_number = ?, "
	            + "dob = ?, "  // Added date of birth field
	            + "email = ?, "
	            + "address = ?, "
	            + "objective = ?, "
	            + "linkedIn = ?, "
	            + "sslc_mark = ?, "
	            + "sslc_institution = ?, "
	            + "sslc_year = ?, "
	            + "hsc_mark = ?, "
	            + "hsc_institution = ?, "
	            + "hsc_year = ?, "
	            + "degree_count = ?, " // Added degree count field
	            + "job_count = ?, "
	            + "tech_skills = ?, "
	            + "soft_skills = ?, "
	            + "certifications = ?, "
	            + "projects = ?, "
	            + "volunteer_experience = ?, "
	            + "languages_spoken = ?, "
	            + "hobbies = ?, "
	            + "publications = ?, "
	            + "profile_image = ?, "
	            + "file_name = ? "
	            + "WHERE id = " + rid; // Assuming 'id' is the unique identifier for the resume.

	    try (Connection connection = Server.startServer();
	         PreparedStatement preparedStatement = connection.prepareStatement(updateQuery)) {

	        // Set parameters for the prepared statement
	    	//preparedStatement.setInt(1, rid);
	        preparedStatement.setString(1, txtName.getText());
	        preparedStatement.setString(2, txtAge.getText());
	        preparedStatement.setString(3, txtPhone.getText());
	        preparedStatement.setString(4, dateBox.getSelectedItem() + "-" + monthBox.getSelectedItem() + "-" + yearBox.getSelectedItem()); // Construct DOB
	        preparedStatement.setString(5, txtEmail.getText());
	        preparedStatement.setString(6, txtAddress.getText());
	        preparedStatement.setString(7, txtObjective.getText());
	        preparedStatement.setString(8, txtLinkedIn.getText());
	        preparedStatement.setString(9, txtsslcMark.getText());
	        preparedStatement.setString(10, txtsslcInstitution.getText());
	        preparedStatement.setString(11, txtsslcYear.getText());
	        preparedStatement.setString(12, txthscMark.getText());
	        preparedStatement.setString(13, txthscInstitution.getText());
	        preparedStatement.setString(14, txthscYear.getText());
	        preparedStatement.setString(15, txtEducation.getText()); // Set degree_count
	        preparedStatement.setString(16, txtJobTitle.getText());
	        preparedStatement.setString(17, txttechSkills.getText());
	        preparedStatement.setString(18, txtsoftSkills.getText());
	        preparedStatement.setString(19, txtCertifications.getText());
	        preparedStatement.setString(20, txtProjects.getText());
	        preparedStatement.setString(21, txtVExp.getText());
	        preparedStatement.setString(22, txtLanguages.getText());
	        preparedStatement.setString(23, txtHobbies.getText());
	        preparedStatement.setString(24, txtPublications.getText());
	        if(imageBytes == null) {
	        	imageBytes = resume.profileImage;
	        }
	        preparedStatement.setBytes(25, imageBytes);
	        preparedStatement.setString(26, resume.fileName);
	        

	        // Execute the update
	        int rowsUpdated = preparedStatement.executeUpdate();
	        queryExecutor.executeQuery(updateQuery);
	        if (rowsUpdated > 0) {
	            System.out.println("Resume updated successfully!");
	        } else {
	            System.out.println("No resume found with the given ID.");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        System.err.println("Error updating resume: " + e.getMessage());
	    }
	}
	public void wakeButtons() {
		btnUploadImage.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		ch = new JFileChooser();
                int returnValue = ch.showOpenDialog(null);
                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    f = ch.getSelectedFile();
                    String path = f.getAbsolutePath();
                    try(FileInputStream iss = new FileInputStream(f)) {
                    	imageBytes = new byte[(int) f.length()];
                        iss.read(imageBytes);
                        try (FileInputStream imageStream = new FileInputStream(f)) {
                            BufferedImage image = ImageIO.read(imageStream);
                            if (image == null) {
                                JOptionPane.showMessageDialog(null, "The uploaded file is not a valid image.");
                                return; // Exit if the image is not valid
                            }
                        } catch (Exception e1) {
                            JOptionPane.showMessageDialog(null, "Error reading the image file.");
                            return; // Exit on error
                        }
                        JOptionPane.showMessageDialog(panel, "Added " + f.getName());
                        image = true;
                    } catch (IOException e1) {
                        e1.printStackTrace();
                    }
                }
            }
        	
        });
		btnSubmit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean isValid = validateForm(txtName, txtAge, txtPhone, 
                        txtEmail, txtAddress, 
                        txtObjective, txtLinkedIn, 
                        txtEducation, txtsslcMark, 
                        txtsslcInstitution, txtsslcYear, 
                        txthscMark, txthscInstitution, 
                        txthscYear, txtJobTitle, 
                        txttechSkills, txtsoftSkills, 
                        txtCertifications, txtProjects, 
                        txtVExp, txtLanguages, 
                        txtHobbies, txtPublications, is, fileName);
				if(isValid) {
					updateResumeInDatabase();
					String query = "SELECT * FROM resumeDetails WHERE id = " + rid;
	                ExecuteStringQuery.executeQuery(query);
					queryExecutor.genertePDFFunction();
					frame.setVisible(false);
				}
				
				
			}
		});
		backButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);
				HomePage page = new HomePage(String.valueOf(rid));
			}
		});
	}
	public static boolean validateForm(JTextField txtName, JTextField txtAge, JTextField txtPhone, 
            JTextField txtEmail, JTextField txtAddress, 
            JTextArea txtObjective, JTextField txtLinkedIn, 
            JTextField txtEducation, JTextField txtsslcMark, 
            JTextField txtsslcInstitution, JTextField txtsslcYear, 
            JTextField txthscMark, JTextField txthscInstitution, 
            JTextField txthscYear, JTextField txtJobTitle, 
            JTextField txttechSkills, JTextField txtsoftSkills, 
            JTextField txtCertifications, JTextField txtProjects, 
            JTextField txtVExp, JTextField txtLanguages, 
            JTextField txtHobbies, JTextField txtPublications, InputStream is, JTextField file) {
		
	    if (txtName.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "Name cannot be empty");
	    	return false;
	    }

// Validate Age
	    try {
	    	int age = Integer.parseInt(txtAge.getText().trim());
	    	if (age <= 0) {
	    		JOptionPane.showMessageDialog(null, "Please enter a valid age");
	    		return false;
	    	}
	    } catch (NumberFormatException e) {
	    		JOptionPane.showMessageDialog(null, "Please enter a valid age");
	    		return false;
	    }

// Validate Phone Number
	    String phonePattern = "^\\d{10}$"; // Adjust pattern as necessary
	    if (!Pattern.matches(phonePattern, txtPhone.getText().trim())) {
	    	JOptionPane.showMessageDialog(null, "Please enter a valid phone number (10 digits)");
	    	return false;
	    }

// Validate Email
	    String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
	    if (!Pattern.matches(emailPattern, txtEmail.getText().trim())) {
	    	JOptionPane.showMessageDialog(null, "Please enter a valid email address");
	    	return false;
	    }

// Validate Address
	    if (txtAddress.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "Address cannot be empty");
	    	return false;
	    }

// Validate Objective
	    if (txtObjective.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "Career objective cannot be empty");
	    	return false;
	    }

// Validate LinkedIn
	    if (txtLinkedIn.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "LinkedIn profile cannot be empty");
	    	return false;
	    }

// Validate Number of Degrees
	    try {
	    	int degrees = Integer.parseInt(txtEducation.getText().trim());
	    	if (degrees <= 0) {
	    		JOptionPane.showMessageDialog(null, "Please enter a valid number of degrees");
	    		return false;
	    	}
	    } catch (NumberFormatException e) {
	    	JOptionPane.showMessageDialog(null, "Please enter a valid number of degrees");
	    	return false;
	    }

// Validate SSLC Mark
	    if (txtsslcMark.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "SSLC Mark cannot be empty");
	    	return false;
	    }

// Validate SSLC Institution
	    if (txtsslcInstitution.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "SSLC Institution cannot be empty");
	    	return false;
	    }

// Validate SSLC Year
	    if (txtsslcYear.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "SSLC Year cannot be empty");
	    	return false;
	    }

// Validate HSC Mark
	    if (txthscMark.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "HSC Mark cannot be empty");
	    	return false;
	    }

// Validate HSC Institution
	    if (txthscInstitution.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "HSC Institution cannot be empty");
	    	return false;
	    }

// Validate HSC Year
	    if (txthscYear.getText().trim().isEmpty()) {
	    	JOptionPane.showMessageDialog(null, "HSC Year cannot be empty");
	    	return false;
	    }

// Validate Job Titles
	    try {
	    	int jobs = Integer.parseInt(txtJobTitle.getText().trim());
	    	if (jobs < 0) {
	    		JOptionPane.showMessageDialog(null, "Please enter a valid number of jobs worked");
	    		return false;
	    	}
	    } catch (NumberFormatException e) {
	    	JOptionPane.showMessageDialog(null, "Please enter a valid number of jobs worked");
	    	return false;
	    }
	    return true;
	}
}
