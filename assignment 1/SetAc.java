package Assignment_1;
import java.sql.*;
public class SetAc {

	public static void main(String[] args) {
		Connection con=null;
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded sucessfully!!");
			con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
			System.out.println("connection created sucessfully!!");
			PreparedStatement ps=con.prepareStatement("select * from student");
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				System.out.println("Student roll no:"+rs.getInt("rollno"));
				System.out.println("student name:"+rs.getString("name"));
				System.out.println("student per:"+rs.getFloat("per"));
			}
			else {
				System.out.println("no student record found");

			}	
			con.close();
		}catch(Exception e) {
			System.out.println("error:"+e);

		}
		}

	}