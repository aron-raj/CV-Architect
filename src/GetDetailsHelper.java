import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GetDetailsHelper {
    public static void fetchEducationDetails(ResumeDetails resume) {
        String query = "SELECT * FROM educationDetails WHERE id = ?";
        try (Connection connection = Server.startServer();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, resume.id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                resume.educationList.add(new EducationDetails(
                    resultSet.getInt("id"),
                    resultSet.getString("degree_name"),
                    resultSet.getInt("degree_year"),
                    resultSet.getString("institution_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void fetchWorkDetails(ResumeDetails resume) {
        String query = "SELECT * FROM workDetails WHERE id = ?";
        try (Connection connection = Server.startServer();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, resume.id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                resume.workList.add(new WorkDetails(
                    resultSet.getInt("id"),
                    resultSet.getString("job_title"),
                    resultSet.getInt("work_year"),
                    resultSet.getString("company_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
