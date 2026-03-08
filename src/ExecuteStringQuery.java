import java.sql.Statement;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExecuteStringQuery {
	static ResumeDetails resumeDetails;
	static ResultSet resultSet;
	int id;
    public static void executeQuery(String query) {
    	
        try (Connection connection = Server.startServer(); 
             Statement statement = connection.createStatement()) {
            if (query.trim().toUpperCase().startsWith("SELECT")) {
                resultSet = statement.executeQuery(query);
                if (resultSet.next()) {
                    resumeDetails = new ResumeDetails(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("phone_number"),
                        resultSet.getString("age"),
                        resultSet.getString("dob"),
                        resultSet.getString("email"),
                        resultSet.getString("address"),
                        resultSet.getString("objective"),
                        resultSet.getString("linkedIn"),
                        resultSet.getString("sslc_mark"),
                        resultSet.getString("sslc_institution"),
                        resultSet.getString("sslc_year"),
                        resultSet.getString("hsc_mark"),
                        resultSet.getString("hsc_institution"),
                        resultSet.getString("hsc_year"),
                        resultSet.getString("degree_count"),
                        resultSet.getString("job_count"),
                        resultSet.getString("tech_skills"),
                        resultSet.getString("soft_skills"),
                        resultSet.getString("certifications"),
                        resultSet.getString("projects"),
                        resultSet.getString("volunteer_experience"),
                        resultSet.getString("languages_spoken"),
                        resultSet.getString("hobbies"),
                        resultSet.getString("publications"),
                        resultSet.getBytes("profile_image"),
                        resultSet.getString("file_name")
                    );

                    // Fetch education and work details
                    GetDetailsHelper.fetchEducationDetails(resumeDetails);
                    GetDetailsHelper.fetchWorkDetails(resumeDetails);
                    
                    System.out.println("Fetched details successfully.");
                }
            } else {
                int rowsAffected = statement.executeUpdate(query);
                System.out.println("Rows affected: " + rowsAffected);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void genertePDFFunction() {
    	new GeneratePDF(resumeDetails);
    }
    public static void PDFReaderFunction(String id) {
    	PDFReader pdfReader = new PDFReader(id, resumeDetails);
		
    }
    public static void updateFunction(String id) {
    	UpdateResumePage page = new UpdateResumePage(id, resumeDetails);
    }
    public static ResumeDetails getResumeDetails() {
    	return resumeDetails;
    }
    public static void makeResumeEmpty() {
    	resumeDetails = null;
    }
}
