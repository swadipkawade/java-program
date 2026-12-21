import java.sql.*;
import java.util.Scanner;

public class C_b_Savepoint {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/office";
        String user = "postgres";
        String password = "";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            con.setAutoCommit(false);

            try {

                PreparedStatement insert = con.prepareStatement(
                    "INSERT INTO employee(empid,empname,salary,dept) VALUES(?,?,?,?)"
                );

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                insert.setInt(1, id);
                insert.setString(2, name);
                insert.setDouble(3, salary);
                insert.setString(4, dept);

                insert.executeUpdate();

                Savepoint sp = con.setSavepoint("AfterInsert");

                System.out.println("Record Inserted Successfully!!!");
                System.out.println("Savepoint Created Successfully!!!");

                System.out.print("Enter Employee ID to Update: ");
                int updateId = sc.nextInt();

                System.out.print("Enter New Salary: ");
                double newSalary = sc.nextDouble();

                PreparedStatement update = con.prepareStatement(
                    "UPDATE employee SET salary=? WHERE empid=?"
                );

                update.setDouble(1, newSalary);
                update.setInt(2, updateId);

                int rows = update.executeUpdate();

                System.out.println(rows + " Record(s) Updated.");

                con.rollback(sp);

                System.out.println("Rollback to Savepoint Successfully!!!");

                con.commit();

                System.out.println("Transaction Committed Successfully!!!");

                insert.close();
                update.close();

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
