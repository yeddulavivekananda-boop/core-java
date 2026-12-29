package worksc;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class updatStudent {
public static void main(String[] args) {
	String sql="update student set course = ? where id =?";
	try (Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(sql)){
		ps.setString(1,"ram");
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
}
}
