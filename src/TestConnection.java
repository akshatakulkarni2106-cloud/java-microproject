import com.college.complaint.DBConnection;

import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        Connection con = DBConnection.getConnection();
        if (con != null)
            System.out.println("MySQL Connected");
        else
            System.out.println("Connection Failed");
    }
}
