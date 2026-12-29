package worksc;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class Deletestudent {
	public static void main(String[]args) {
		String sql="DELETE FROM student WHERE  rollno = ?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1,"24g01a3259");
			int result =ps.executeUpdate();
			if(result>0) {
				System.out.println("Student Deleted Successfully!");
			}else {
				System.out.println("Student Not Found");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}