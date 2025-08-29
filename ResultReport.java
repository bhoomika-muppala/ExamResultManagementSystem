import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ResultReport {
    public void viewAllResults() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM results";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("----- All Exam Results -----");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("result_id") +
                        ", Name: " + rs.getString("student_name") +
                        ", Subject: " + rs.getString("subject") +
                        ", Marks: " + rs.getInt("marks") +
                        ", Grade: " + rs.getString("grade"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTopScorers() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM results ORDER BY marks DESC LIMIT 3";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("----- Top 3 Scorers -----");
            while (rs.next()) {
                System.out.println(rs.getString("student_name") +
                        " - " + rs.getInt("marks") + " marks (" + rs.getString("grade") + ")");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewPassFailList() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT student_name, subject, marks FROM results";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("----- Pass/Fail List -----");
            while (rs.next()) {
                String status = (rs.getInt("marks") >= 40) ? "Pass" : "Fail";
                System.out.println(rs.getString("student_name") + " - " +
                        rs.getString("subject") + " : " + status);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
