package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Deletestudent {
	public static void main(String[] args) {
		String sql = "DELETE FROM stubents WHERE id = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, 2);
			int result = ps.executeUpdate();
			if (result > 0) {
				System.out.println("Student Deleted Successfully!");
			} else {
				System.out.println("Student Not Found");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
