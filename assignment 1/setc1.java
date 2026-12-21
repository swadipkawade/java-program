import java.sql.*;
import java.util.Scanner;

public class C_a_Transaction {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/tybcs";
        String user = "postgres";
        String password = "";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            con.setAutoCommit(false);

            try {

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student(rollno,name,\"class\",totalmarks) VALUES(?,?,?,?)"
                );

                System.out.println("Enter FIRST Student Details:");

                System.out.print("Roll No: ");
                int r1 = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String n1 = sc.nextLine();

                System.out.print("Class: ");
                String c1 = sc.nextLine();

                System.out.print("Total Marks: ");
                int m1 = sc.nextInt();

                ps.setInt(1, r1);
                ps.setString(2, n1);
                ps.setString(3, c1);
                ps.setInt(4, m1);

                ps.executeUpdate();

                con.commit();

                System.out.println("First Record Committed Successfully!!!");

                System.out.println("\nEnter SECOND Student Details:");

                System.out.print("Roll No: ");
                int r2 = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String n2 = sc.nextLine();

                System.out.print("Class: ");
                String c2 = sc.nextLine();

                System.out.print("Total Marks: ");
                int m2 = sc.nextInt();

                ps.setInt(1, r2);
                ps.setString(2, n2);
                ps.setString(3, c2);
                ps.setInt(4, m2);

                ps.executeUpdate();

                if(m2 == 92) {

                    con.rollback();

                    System.out.println("Second Record Rollback Successfully!!!");
                }
                else {

                    con.commit();

                    System.out.println("Second Record Committed Successfully!!!");
                }

                ps.close();

            }
            catch(Exception e) {
                con.rollback();
                throw e;
            }
            finally {
                con.setAutoCommit(true);
            }

        }
        catch(Exception e) {
            System.out.println("ERROR: " + e);
        }
    }
}
