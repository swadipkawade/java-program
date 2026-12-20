package Assignment1;

import java.sql.*;
import java.util.*;

class SetBc
{
    public static void main(String args[]) throws Exception
    {
        Class.forName("org.postgresql.Driver");

        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/sarthak", "postgres", "");

        Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);

        ResultSet rs = st.executeQuery("select * from employee");

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Forward");
        System.out.println("2. Backward");
        System.out.println("3. First");
        System.out.println("4. Last");
        System.out.println("5. Specific Row");

        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        boolean found = false;

        switch(ch)
        {
            case 1:
                found = rs.next();
                break;

            case 2:
                rs.afterLast();
                found = rs.previous();
                break;

            case 3:
                found = rs.first();
                break;

            case 4:
                found = rs.last();
                break;

            case 5:
                System.out.print("Enter row number: ");
                int n = sc.nextInt();
                found = rs.absolute(n);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        if(found)
        {
            System.out.println("ID: " + rs.getInt("empid"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Salary: " + rs.getDouble("salary"));
            System.out.println("Department: " + rs.getString("dept"));
        }
        else if(ch >= 1 && ch <= 5)
        {
            System.out.println("No Record Found");
        }

        con.close();
        sc.close();
    }
}


