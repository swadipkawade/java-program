package Assignment_1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
public class SetAf {
		public static void main(String[] args) {
			Connection con=null;
			Statement stmt=null;
			try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded sucessfully!!");
			con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
			System.out.println("connection created sucessfully!!");
			stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("select * from student");
			ResultSetMetaData rsmd=rs.getMetaData();
			int n=rsmd.getColumnCount();
			System.out.println("table name:student");
			for(int i=1;i<=n;i++) {
			System.out.println("column name:"+rsmd.getColumnName(i));
			System.out.println("data type:"+rsmd.getColumnTypeName(i));
			}
			con.close();
			}catch(Exception e) {
				System.out.println("error:"+e);
			}
		}

	}

