package worksc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class student {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your rollno:");
		String rollno = sc.nextLine();

		System.out.println("Enter your name:");
		String name = sc.nextLine();

		System.out.println("Enter your marks:");
		int marks = sc.nextInt();

		sc.close();

		String sql = "INSERT INTO student (rollno, name, marks) VALUES (?, ?, ?)";

		try (Connection con = DBConnection.getConnection()) {

			if (con == null) {
				System.out.println("Database connection failed!");
				return;
			}

			try (PreparedStatement ps = con.prepareStatement(sql)) {

				ps.setString(1, rollno);
				ps.setString(2, name);
				ps.setInt(3, marks);

				int result = ps.executeUpdate();

				if (result > 0) {
					System.out.println("Student Inserted Successfully!");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}