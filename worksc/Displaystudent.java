package worksc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Displaystudent {
	public static void main(String[] args) {
		String sql = "SELECT * FROM student";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				System.out.println("rool_No: " + rs.getString("rollno"));
				System.out.println("NAME: " + rs.getString("name"));
				System.out.println("MARKS: " + rs.getInt("marks"));
				System.out.println("_____________________");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
