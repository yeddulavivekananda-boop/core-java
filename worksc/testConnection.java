package worksc;

import java.sql.Connection;

public class testConnection {
	public static void main(String[] arge) {
		Connection con = DBConnection.getConnection();
		if (con != null) {
			System.out.println("JDBC Connection Successful!");

		} else {
			System.out.println("Connection fail!");
		}

	}

}
