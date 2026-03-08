import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class PDFReader {
	ResumeDetails resume;
	String rid;
    public PDFReader(String id, ResumeDetails resume) {
    	this.resume = resume;
    	this.rid = id;
        try {
        	
            // Specify the path to your PDF file
        	String file1 = "C:\\Users\\aronr\\generated_pdfs\\";
        	String name = resume.fileName;
        	String fileName = file1 + name;
            File file = new File(fileName); // Update the path"

            // Check if the desktop is supported
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();
                if (file.exists()) {
                    // Open the PDF file
                    desktop.open(file);
                } else {
                    System.out.println("File does not exist.");
                }
            } else {
                System.out.println("Desktop is not supported.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}