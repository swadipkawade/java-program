import java.sql.*;

public class C_c_Investment_Firm {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/office";
        String user = "postgres";
        String password = "";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement()) {

            System.out.println("Connected Successfully!!!");

            st.executeUpdate(
                "INSERT INTO emp VALUES " +
                "(1,'Amit','Pune','9000000001',30), " +
                "(2,'Neha','Nashik','9000000002',28), " +
                "(3,'Rahul','Mumbai','9000000003',32) " +
                "ON CONFLICT (empid) DO NOTHING"
            );

            st.executeUpdate(
                "INSERT INTO investor(invno,invname,invdate,invamt,empid) VALUES " +
                "(101,'Amit','2026-01-10',50000,1), " +
                "(102,'Neha','2026-02-15',75000,2), " +
                "(103,'Kiran','2026-03-20',40000,NULL) " +
                "ON CONFLICT (invno) DO NOTHING"
            );

            System.out.println("\nDistinct Names of Employees or Investors or Both:");

            ResultSet rs1 = st.executeQuery(
                "SELECT empname AS person_name FROM emp " +
                "UNION " +
                "SELECT invname AS person_name FROM investor " +
                "ORDER BY person_name"
            );

            while(rs1.next()) {
                System.out.println(rs1.getString("person_name"));
            }

            rs1.close();

            System.out.println("\nEmployees Who Are NOT Investors:");

            ResultSet rs2 = st.executeQuery(
                "SELECT e.empname FROM emp e " +
                "WHERE NOT EXISTS " +
                "(SELECT 1 FROM investor i WHERE i.empid = e.empid) " +
                "ORDER BY e.empname"
            );

            while(rs2.next()) {
                System.out.println(rs2.getString("empname"));
            }

            rs2.close();

        }
        catch(Exception e) {
            System.out.println("ERROR: " + e);
        }
    }
}
