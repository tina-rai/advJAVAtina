import java.sql.*;

public class DB {
    // Database configuration
    // Use 127.0.0.1 instead of localhost to match the permission we just set
static final String URL = "jdbc:mysql://127.0.0.1:3306/test?useSSL=false";
static final String USER = "root"; 
static final String PASS = "admin123";

    public static void main(String[] args) {
        Connection conn = null;
        try {
            // 1. Manually register the driver (Fixes the "No suitable driver" error)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish connection
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("--- Connected to MySQL successfully! ---");

            // 3. INSERT operation
            String insertSql = "INSERT INTO users (name, email) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, "Tina");
                pstmt.setString(2, "tina@example.com");
                pstmt.executeUpdate();
                System.out.println("Insert successful.");
            }

            // 4. SELECT operation
            String selectSql = "SELECT * FROM users";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {
                System.out.println("Current Records:");
                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt(1) + " | Name: " + rs.getString(2) + " | Email: " + rs.getString(3));
                }
            }

            // 5. UPDATE operation
            String updateSql = "UPDATE users SET email = ? WHERE name = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                pstmt.setString(1, "updated_tina@example.com");
                pstmt.setString(2, "Tina");
                int rows = pstmt.executeUpdate();
                System.out.println("Update successful (" + rows + " row(s) affected).");
            }

            // 6. DELETE operation
            String deleteSql = "DELETE FROM users WHERE name = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
                pstmt.setString(1, "Tina");
                int rows = pstmt.executeUpdate();
                System.out.println("Delete successful (" + rows + " row(s) affected).");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Error: MySQL Driver JAR not found in classpath!");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}