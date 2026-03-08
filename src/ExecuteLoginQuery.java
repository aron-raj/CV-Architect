import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ExecuteLoginQuery {
    private ArrayList<String> nameArray;
    private ArrayList<String> passwordArray;
    private ArrayList<String> idArray;

    public ExecuteLoginQuery() {
        nameArray = new ArrayList<>();
        passwordArray = new ArrayList<>();
        idArray = new ArrayList<>();
    }

    public void executeQuery(String query, String name, String password){
        try (Connection connection = Server.startServer();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, name);
            if (password != null) {
                preparedStatement.setString(2, password);
            }

            if (query.trim().toUpperCase().startsWith("SELECT")) {
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    setArrays(resultSet);
                }
            } else {
            	try {
            		int rowsAffected = preparedStatement.executeUpdate();
                	System.out.println("Rows affected: " + rowsAffected);
                	new LoginPage2();
            	}catch(SQLIntegrityConstraintViolationException e) {
            		JOptionPane.showMessageDialog(null, "Username already Exists.");
            		new RegisterPage();
            		e.printStackTrace();
            		
            	}
            	
                
                
				
            }
        } catch (SQLException e) {
            System.err.println("SQL Exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void setArrays(ResultSet resultSet) throws SQLException {
        while (resultSet.next()) {
            String name = resultSet.getString("name");
            String password = resultSet.getString("password");
            String id = resultSet.getString("id");

            nameArray.add(name);
            passwordArray.add(password);
            idArray.add(id);
        }
    }

    public ArrayList<String> getNameArray() {
        return nameArray;
    }

    public ArrayList<String> getPasswordArray() {
        return passwordArray;
    }

    public ArrayList<String> getIDArray() {
        return idArray;
    }

    public int getLength() {
        return nameArray.size();
    }
}
