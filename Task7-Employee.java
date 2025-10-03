import java.sql.*;
import java.util.Scanner;

public class EmployeeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb", "root", "password");

            while (true) {
                System.out.println("\n--- Employee Database Menu ---");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();

                    PreparedStatement ps = con.prepareStatement("INSERT INTO employee VALUES(?,?,?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setDouble(3, sal);
                    ps.executeUpdate();
                    System.out.println("Employee Added!");

                } else if (choice == 2) { 
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM employee");
                    while (rs.next()) {
                        System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3));
                    }

                } else if (choice == 3) {
                    System.out.print("Enter ID to Update: ");
                    int id = sc.nextInt();
                    System.out.print("Enter New Salary: ");
                    double sal = sc.nextDouble();

                    PreparedStatement ps = con.prepareStatement("UPDATE employee SET salary=? WHERE id=?");
                    ps.setDouble(1, sal);
                    ps.setInt(2, id);
                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Updated!" : "Employee Not Found");

                } else if (choice == 4) {
                    System.out.print("Enter ID to Delete: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement("DELETE FROM employee WHERE id=?");
                    ps.setInt(1, id);
                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Deleted!" : "Employee Not Found");

                } else {
                    con.close();
                    System.out.println("Goodbye!");
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
