package Assignment1;
import java.util.Scanner;
import java.sql.*;
public class SetBd 
{
	public static void main(String args[])
	{
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		Scanner sc = new Scanner(System.in);
		
		try
		{
			Class.forName("org.postgresql.Driver");
			
			conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/sarthak","postgres","");
			System.out.println("Connection created!!!");
			
			stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			
			rs = stmt.executeQuery("select * from student");
			
			int ch;
			do
			{
				System.out.println("\n1.Update Record");
				System.out.println("2.Delete record");
				System.out.println("3.Exit");
				
				System.out.println("Enter choice : ");
				ch = sc.nextInt();
				
				switch(ch)
				{
					case 1 :
					{
						//Updating student record
						System.out.println("Enter roll no : ");
						int roll = sc.nextInt();
						sc.nextLine();
						
						System.out.println("Enter new name : ");
						String name = sc.nextLine();
						
						System.out.println("Enter new marks : ");
						int marks = sc.nextInt();
						
						rs.beforeFirst();
						
						boolean found = false;
						
						while(rs.next())
						{
							if(rs.getInt("rollno")==roll)
							{
								//update row
								rs.updateString("name",name);
								rs.updateInt("marks",marks);
								rs.updateRow();
								System.out.println("Records updated sucessfullyy!!!");
								found = true;
								break;
							}
						}
						if(!found)
						{
							System.out.println("Record not found!!!");
						}
						break;
					}
					
					case 2 :
					{
						//Delete student record
						System.out.println("Enter roll no : ");
						int roll = sc.nextInt();
						
						rs.beforeFirst();
						
						boolean found = false;
						
						while(rs.next())
						{
							if(rs.getInt("rollno")==roll)
							{
								rs.deleteRow();
								System.out.println("Record deleted successfully!!!");
								
								found = true;
								break;
							}
						}
						if(!found)
						{
							System.out.println("Record not found");
						}
						break;
					}
					
					case 3 : 
						System.out.println("Program terminated!!!");
						break;
						
					default:
						System.out.println("Invalid choice!!!");
				}
				
			}while(ch!=3);
			
			rs.close();
			stmt.close();
			conn.close();
		}
		catch(Exception e)
		{
			System.out.println("Error : " + e);
		}
		

		sc.close();
	}

}