package Assignment_1;
import java.sql.*;
import java.util.Scanner;
public class SetAd {

	public static void main(String[] args) {
		Connection con=null;
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded sucessfully!!");
			con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
			System.out.println("connection created sucessfully!!");
			System.out.println("enter student roll no:");
			int rollno=sc.nextInt();
			System.out.println("enter student name:");
			String name=sc.next();
			System.out.println("enter student per:");
			Float per=sc.nextFloat();
			PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?)");
			ps.setInt(1, rollno);
			ps.setString(2, name);
			ps.setFloat(3, per);
            int i=ps.executeUpdate();
			if(i>0) {
				System.out.println(" student record inserted");
			}
			else {
				System.out.println("no student record found");

			}	
//			to update
			System.out.println("enter student update roll no:");
			int r=sc.nextInt();
			System.out.println("enter student updated per:");
			Float p=sc.nextFloat();
			PreparedStatement ps1=con.prepareStatement("update student set per=? where rollno=?");
			ps1.setFloat(1, p);
			ps1.setInt(2, r);
			System.out.println(" student record updated");
            ps1.executeUpdate();
//            TO DELETE
            System.out.println("enter student roll no to delete record:");
			int rno=sc.nextInt();
			PreparedStatement ps2=con.prepareStatement("delete from student where rollno=?");
         	ps2.setInt(1, rno);
         	ps2.executeUpdate();
			System.out.println(" student record deleted sucessfully");
			sc.close();
			con.close();
		}catch(Exception e) {
			System.out.println("error:"+e);

		}
		}

	}