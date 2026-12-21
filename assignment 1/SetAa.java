package Assignment_1;
import java.sql.*;
public class SetAa {
public static void main(String args[])
{
Connection con=null;
Statement stmt=null;
try
{
Class.forName("org.postgresql.Driver");
System.out.println("Driver loaded sucessfully!!");
con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
System.out.println("connection created sucessfully!!");
stmt=con.createStatement();
int ans=stmt.executeUpdate("insert into student values(11,'abc',70.9)");
System.out.println(ans+"Student record inserted sucessfully!");
stmt.close();
con.close();
}
catch(Exception e)
{
System.out.println("error:"+e);
}
}
}