package Assignment_1;
import java.sql.*;
import java.util.Scanner;
public class SetAb {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	Connection con=null;
	try {
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded sucessfully!!");
		con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
		System.out.println("connection created sucessfully!!");
		System.out.println("enter emp id:");
		int eid=sc.nextInt();
		PreparedStatement ps=con.prepareStatement("select * from employee where eid=?");
		ps.setInt(1, eid);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			System.out.println("employee id:"+rs.getInt("eid"));
			System.out.println("employee name:"+rs.getString("ename"));
			System.out.println("employee salary:"+rs.getFloat("esal"));
			System.out.println("employee department:"+rs.getString("edpt"));
		}
		else {
			System.out.println("no employee record found");

		}	
		sc.close();
		con.close();
	}catch(Exception e) {
		System.out.println("error:"+e);

	}
	}

}
