package com.student;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentManagement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name:");
		String name = sc.nextLine();
		System.out.println("Enter your mail:");
		String email = sc.nextLine();
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter your course:");
		String course = sc.nextLine();
		sc.close();
		String sql = "INSERT INTO stubents" + "(name ,email,age ,course)" + "VALUE(?,?,?,?)";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, age);
			ps.setString(4, course);
			int result = ps.executeUpdate();
			if (result > 0) {
				System.out.println("Student Inserted Successfully!");
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		sc.close();
	}

}