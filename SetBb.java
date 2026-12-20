package Assignment1;

import java.sql.*;

import java.util.Scanner;

public class SetBb {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Connection con = null;
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded sucessfully!!");
			con = DriverManager.getConnection("jdbc:postgresql://localhost/sarthak", "postgres", " ");
			System.out.println("connection created sucessfully!!");
			int ch;
			do {
				System.out.println("\n1.insert");
				System.out.println("2.Modify");
				System.out.println("3.Delete");
				System.out.println("4.Search");
				System.out.println("5.view all");
				System.out.println("6.exit");
				System.out.println("enter your chioce:");
				ch = sc.nextInt();
				PreparedStatement ps;
				switch (ch) {
				case 1:     //insert
					System.out.println("model no:");
					int mno = sc.nextInt();
					System.out.println("name:");
					String name = sc.next();
					System.out.println("color:");
					String color = sc.next();
					System.out.println("sim type:");
					String sim = sc.next();
					System.out.println("network type:");
					String net = sc.next();
					System.out.println("battery capacity:");
					int bat = sc.nextInt();
					System.out.println("internal storage:");
					int stor = sc.nextInt();
					System.out.println("ram:");
					int ram = sc.nextInt();
					System.out.println("processor type:");
					String proc = sc.next();

					ps = con.prepareStatement("insert into mobile values(?,?,?,?,?,?,?,?,?)");
					ps.setInt(1, mno);
					ps.setString(2, name);
					ps.setString(3, color);
					ps.setString(4, sim);
					ps.setString(5, net);
					ps.setInt(6, bat);
					ps.setInt(7, stor);
					ps.setInt(8, ram);
					ps.setString(9, proc);
					ps.executeUpdate();
					System.out.println("inserted ");
					break;

				case 2:     //modify
					System.out.println("model no to modify:");
					int r = sc.nextInt();
					System.out.println("new name:");
					String n = sc.next();
					System.out.println("new color:");
					String col = sc.next();
					System.out.println("new sim type:");
					String s = sc.next();
					System.out.println("new network type:");
					String nt = sc.next();
					System.out.println("new battery capacity:");
					int b = sc.nextInt();
					System.out.println("new internal storage:");
					int st = sc.nextInt();
					System.out.println("new ram:");
					int rm = sc.nextInt();
					System.out.println("new processor type:");
					String pr = sc.next();

					ps = con.prepareStatement(
							"update mobile set name=?,color=?,simtype=?,networktype=?,batterycapacity=?,internamlstorage=?,ram=?,processortype=? where modelno=?");
					ps.setString(1, n);
					ps.setString(2, col);
					ps.setString(3, s);
					ps.setString(4, nt);
					ps.setInt(5, b);
					ps.setInt(6, st);
					ps.setInt(7, rm);
					ps.setString(8, pr);
					ps.setInt(9, r);
					ps.executeUpdate();
					System.out.println("updated ");
					break;

				case 3:     //delete
					System.out.println("enter model no to delete record:");
					int rno = sc.nextInt();
					ps = con.prepareStatement("delete from mobile where modelno=?");
					ps.setInt(1, rno);
					ps.executeUpdate();
					System.out.println("deleted ");
					break;

				case 4://search
					System.out.println("enter model no to search:");
					int rn = sc.nextInt();
					ps = con.prepareStatement("select * from mobile where modelno=?");
					ps.setInt(1, rn);
					ResultSet rs = ps.executeQuery();
					if (rs.next()) {
						System.out.println("Mobile Found");
						System.out.println("Model No:" + rs.getInt(1));
						System.out.println("Name:" + rs.getString(2));
						System.out.println("Color:" + rs.getString(3));
						System.out.println("SIM Type:" + rs.getString(4));
						System.out.println("Network Type:" + rs.getString(5));
						System.out.println("Battery Capacity:" + rs.getInt(6));
						System.out.println("Internal Storage:" + rs.getInt(7));
						System.out.println("RAM:" + rs.getInt(8));
						System.out.println("Processor Type:" + rs.getString(9));
					} else {
						System.out.println("Not found ");
					}
					break;

				case 5:
					ps = con.prepareStatement("select * from mobile");
					ResultSet rs1 = ps.executeQuery();
					while (rs1.next()) {
						System.out.println("Mobile Found");
						System.out.println("\nModel No:" + rs1.getInt(1));
						System.out.println("Name:" + rs1.getString(2));
						System.out.println("Color:" + rs1.getString(3));
						System.out.println("SIM Type:" + rs1.getString(4));
						System.out.println("Network Type:" + rs1.getString(5));
						System.out.println("Battery Capacity:" + rs1.getInt(6));
						System.out.println("Internal Storage:" + rs1.getInt(7));
						System.out.println("RAM:" + rs1.getInt(8));
						System.out.println("Processor Type:" + rs1.getString(9));
					}
					break;

				case 6:
					System.out.println("exiting ");
					break;

				default:
					System.out.println("invalid choice ");
				}
			} while (ch != 6);
		} catch (Exception e) {
			System.out.println("error" + e);
		}
		sc.close();
	}
}