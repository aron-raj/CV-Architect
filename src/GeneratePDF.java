import java.awt.image.BufferedImage;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Blob;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

public class GeneratePDF {
    ResumeDetails resume;
    static boolean bool = false;
    public GeneratePDF(ResumeDetails resume) {
        this.resume = resume;
        generatePdf();
    }

    private void generatePdf() {
        try {
            String file = resume.fileName;

            //String dirPath = "C:\\Users\\aronr\\generated_pdfs\\";
            String dirPath = "C:" + File.separator + "Users" + File.separator + "aronr" + File.separator + "generated_pdfs" + File.separator;
            File dir = new File(dirPath);
            if (!dir.exists()) {
                dir.mkdirs(); // Create the directory if it doesn't exist
            }

            
            Document document = new Document();

            try (FileOutputStream outputStream = new FileOutputStream(new File(dirPath, file));
                 BufferedOutputStream bos = new BufferedOutputStream(outputStream)) {
                PdfWriter.getInstance(document, bos);
                document.open();
                document.setMargins(36, 36, 36, 36);
                Font titleFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD);
                Paragraph title = new Paragraph("Resume", titleFont);
                title.setAlignment(Element.ALIGN_CENTER); // Center the title
                document.add(title);

                
                if (resume.profileImage != null && resume.profileImage.length > 0) {
                    byte[] imageBytes = resume.profileImage;
                    
                    try (ByteArrayInputStream bis = new ByteArrayInputStream(imageBytes)) {
                        BufferedImage bufferedImage = ImageIO.read(bis);
                        
                        if (bufferedImage != null) {
                            Image profileImage = Image.getInstance(bufferedImage, null);
                            profileImage.setAlignment(Element.ALIGN_RIGHT);
                            profileImage.scaleToFit(136, 172); // Resize to passport size
                            document.add(profileImage);
                        } else {
                            System.out.println("BufferedImage is null. ImageIO.read failed.");
                        }
                    } catch (IOException e) {
                        System.out.println("Error reading image from byte array: " + e.getMessage());
                        e.printStackTrace();
                    }
                } else {
                    System.out.println("Profile image data is NULL or empty.");
                }


                // Add personal details
                document.add(new Paragraph("\n"));
                document.add(new Paragraph("Personal Details:", titleFont));
                document.add(new Paragraph("\n"));
                document.add(new Paragraph("Name: " + resume.name));
                document.add(new Paragraph("Phone: " + resume.phoneNumber));
                document.add(new Paragraph("Age: " + resume.age));
                document.add(new Paragraph("DOB: " + resume.dob));
                document.add(new Paragraph("Email: " + resume.email));
                document.add(new Paragraph("Address: " + resume.address));
                document.add(new Paragraph("LinkedIn: " + resume.linkedIn));
                document.add(new Paragraph("Objective: " + resume.objective));
                
                

                // Add profile image
                document.add(new Paragraph("\n"));
                document.add(new Paragraph("Education Details:", titleFont));
                document.add(new Paragraph("\n"));
                document.add(new Paragraph("SSLC Mark: " + resume.sslcMark));
                document.add(new Paragraph("SSLC Institution: " + resume.sslcInstitution));
                document.add(new Paragraph("SSLC Year: " + resume.sslcYear));
                document.add(new Paragraph("\n"));
                document.add(new Paragraph("HSC Mark: " + resume.hscMark));
                document.add(new Paragraph("HSC Institution: " + resume.hscInstitution));
                document.add(new Paragraph("HSC Year: " + resume.hscYear));
                document.add(new Paragraph("\n"));
                // Add education details
                if (!resume.educationList.isEmpty()) {
                    
                    for (EducationDetails edu : resume.educationList) {
                        document.add(new Paragraph("  Degree: " + edu.degreeName + ", Year: " + edu.degreeYear + 
                                                   ", Institution: " + edu.institutionName));
                    }
                }

                // Add work details
                if (!resume.workList.isEmpty()) {
                    document.add(new Paragraph("Work Details:", titleFont));
                    document.add(new Paragraph("\n"));
                    for (WorkDetails work : resume.workList) {
                        document.add(new Paragraph("  Job Title: " + work.jobTitle + ", Year: " + work.workYear + 
                                                   ", Company: " + work.companyName));
                    }
                }
                document.add(new Paragraph("\n"));
                if(!resume.techSkills.isEmpty() || !resume.softSkills.isEmpty() || !resume.certifications.isEmpty() || !resume.projects.isEmpty() || !resume.volunteerExperience.isEmpty() || !resume.languagesSpoken.isEmpty() || !resume.hobbies.isEmpty() || !resume.publications.isEmpty()) {
                
                	
                	document.add(new Paragraph("Skills", titleFont));
                    document.add(new Paragraph("\n"));
                    if(!resume.techSkills.isEmpty()) {
                    	document.add(new Paragraph("Tech Skills: " + resume.techSkills));
                    }
                    if(!resume.softSkills.isEmpty()) {
                    	document.add(new Paragraph("Soft Skills: " + resume.softSkills));
                    }
                    if(!resume.certifications.isEmpty()) {
                    	document.add(new Paragraph("Certifications: " + resume.certifications));
                    }
                    if(!resume.projects.isEmpty()) {
                    	document.add(new Paragraph("Projects: " + resume.projects));
                    }
                    if(!resume.volunteerExperience.isEmpty()) {
                    	document.add(new Paragraph("Volunteer Experience: " + resume.volunteerExperience));
                    }
                    if(!resume.languagesSpoken.isEmpty()) {
                    	document.add(new Paragraph("Languages Spoken: " + resume.languagesSpoken));
                    }
                    if(!resume.hobbies.isEmpty()) {
                    	document.add(new Paragraph("Hobbies: " + resume.hobbies));
                    }
                    if(!resume.publications.isEmpty()) {
                    	document.add(new Paragraph("Publications: " + resume.publications));
                    }
                }

                document.close();
                System.out.println("PDF generated successfully!");
                bool = true;
                HomePage page = new HomePage(String.valueOf(resume.id));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static boolean getBool() {
    	return bool;
    }
}
