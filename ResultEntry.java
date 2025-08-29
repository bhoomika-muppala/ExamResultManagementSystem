import java.sql.Connection;
import java.sql.PreparedStatement;

public class ResultEntry {
    public void addResult(Result result) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO results (student_name, subject, marks, grade) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, result.getStudentName());
            ps.setString(2, result.getSubject());
            ps.setInt(3, result.getMarks());
            ps.setString(4, result.getGrade());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Result added successfully for " + result.getStudentName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
