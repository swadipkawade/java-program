package Assignment_1;
import java.sql.*;
import java.util.Scanner;
public class SetBa {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Connection con=null;
		try{
			Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded sucessfully!!");
		con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
		System.out.println("connection created sucessfully!!");
		int ch;
		do {
		System.out.println("1.insert");
		System.out.println("2.Modify");
		System.out.println("3.Delete");
		System.out.println("4.Search");
		System.out.println("5.view all");
		System.out.println("6.exit");
		System.out.println("enter your chioce:");
		ch=sc.nextInt();
		PreparedStatement ps;
		switch(ch) {
		case 1:
			System.out.println("roll no:");
			int roll=sc.nextInt();
			System.out.println("name:");
			String name=sc.next();
			System.out.println("class");
			String cls=sc.next();
			System.out.println("marks:");
			int mrk=sc.nextInt();
			ps=con.prepareStatement("insert into student values(?,?,?,?)");
			ps.setInt(1,roll);
			ps.setString(2,name);
			ps.setString(3, cls);
			ps.setInt(4, mrk);
			ps.executeUpdate();
			System.out.println("inserted ");
			break;
		case 2:
			System.out.println("new roll no:");
			int r=sc.nextInt();
			System.out.println("new name:");
			String n=sc.next();
			System.out.println("new class");
			String c=sc.next();
			System.out.println("new marks:");
			int m=sc.nextInt();
			ps=con.prepareStatement("update student set name=?,class=?,totmarks=? where rollno=?");
			ps.setString(1,n);
			ps.setString(2, c);
			ps.setInt(3, m);
			ps.setInt(4,r);
			ps.executeUpdate();
			System.out.println("updated ");
			break;
		case 3:
			System.out.println("enter roll no to delete record:");
			int rno=sc.nextInt();
			ps=con.prepareStatement("delete from student where rollno=?");
			ps.setInt(1,rno);
			ps.executeUpdate();
			System.out.println("deleted ");
			break;
		case 4:
			System.out.println("enter roll no to search:");
			int rn=sc.nextInt();
			ps=con.prepareStatement("select * from student where rollno=?");
			ps.setInt(1,rn);
			ps.executeUpdate();
			System.out.println("found ");
			break;
		case 5:
			ps=con.prepareStatement("select * from student");
			ps.executeUpdate();
			break;
		case 6:
			System.out.println("exiting ");
			break;
		default:
			System.out.println("invalid choice ");
		}
	}while(ch!=6);
		}catch(Exception e){
			System.out.println("error"+e);

		}
	}

}
