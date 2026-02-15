package com.college.complaint;

import java.sql.*;
import java.util.Vector;

public class ComplaintService {

    public static void addComplaint(Complaint c) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO complaints(student_name,category,description,status) VALUES(?,?,?,?)");
            ps.setString(1,c.getName());
            ps.setString(2,c.getCategory());
            ps.setString(3,c.getDescription());
            ps.setString(4,c.getStatus());
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }

    public static Vector<Vector<String>> getAllComplaints() {
        Vector<Vector<String>> data = new Vector<>();
        try {
            ResultSet rs = DBConnection.getConnection()
                    .prepareStatement("SELECT * FROM complaints")
                    .executeQuery();
            while(rs.next()){
                Vector<String> row = new Vector<>();
                row.add(rs.getString("id"));
                row.add(rs.getString("student_name"));
                row.add(rs.getString("category"));
                row.add(rs.getString("description"));
                row.add(rs.getString("status"));
                data.add(row);
            }
        } catch(Exception e){ e.printStackTrace(); }
        return data;
    }

    public static void updateStatus(int id, String status) {
        try {
            PreparedStatement ps = DBConnection.getConnection()
                    .prepareStatement("UPDATE complaints SET status=? WHERE id=?");
            ps.setString(1,status);
            ps.setInt(2,id);
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }

    public static String getStatusByName(String name) {
        try {
            PreparedStatement ps = DBConnection.getConnection()
                    .prepareStatement("SELECT status FROM complaints WHERE student_name=?");
            ps.setString(1,name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) return "Status: "+rs.getString("status");
        } catch(Exception e){}
        return "No complaint found";
    }
}
