package com.student;
import java.sql.Connection;
	import java.sql.PreparedStatement;

	public class updatstudent {
		
		public static void main(String[] args) {
			String sql="update stubents set course = ? where id =?";
			try (Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql);){
				ps.setString(1,"Spring boot");
				ps.setInt(2, 2);
				int result =ps.executeUpdate();
				if(result >0) {
					System.out.println("Student updated Successfully!");
				}else {
					System.out.println("Student not found!");
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
			
			// TODO Auto-generated method stub

		}

}
