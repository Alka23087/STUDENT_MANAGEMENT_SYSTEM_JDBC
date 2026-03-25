import java.sql.*;
import java.util.*;
import java.text.*;

public class StudentManagementSystemJDBC {

    Connection con;

    // Connect to database
    public void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/StudentDb",
                "root",
                "root@123##alka"   
            );
        } catch (Exception e) {
            System.out.println("Connection Error: " + e);
        }
    }

    public void addRecord() {
        try {
            connect();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Roll: ");
            int roll = sc.nextInt();

            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter DOB (yyyy-mm-dd): ");
            String sdob = sc.next();

            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date udob = formatter.parse(sdob);
            java.sql.Date dob = new java.sql.Date(udob.getTime());

            System.out.print("Enter Gender: ");
            String gender = sc.next();

            System.out.print("Enter Course: ");
            String course = sc.next();

            System.out.print("Enter Fee: ");
            float fee = sc.nextFloat();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO student VALUES(?,?,?,?,?,?)"
            );

            ps.setInt(1, roll);
            ps.setString(2, name);
            ps.setDate(3, dob);
            ps.setString(4, gender);
            ps.setString(5, course);
            ps.setFloat(6, fee);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("✅ Record Inserted");
            else
                System.out.println("❌ Insert Failed");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void showRecords() {
        try {
            connect();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");

            System.out.println("\nRoll\tName\tDOB\tGender\tCourse\tFee");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + "\t" +
                    rs.getString(2) + "\t" +
                    rs.getDate(3) + "\t" +
                    rs.getString(4) + "\t" +
                    rs.getString(5) + "\t" +
                    rs.getFloat(6)
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
     public void updateRecord() {
        try {
            connect();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Roll to update: ");
            int roll = sc.nextInt();

            System.out.print("New Name: ");
            String name = sc.next();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE student SET name=? WHERE roll=?"
            );

            ps.setString(1, name);
            ps.setInt(2, roll);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("✅ Updated");
            else
                System.out.println("❌ Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteRecord() {
        try {
            connect();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Roll to delete: ");
            int roll = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM student WHERE roll=?"
            );

            ps.setInt(1, roll);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("✅ Deleted");
            else
                System.out.println("❌ Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystemJDBC obj = new StudentManagementSystemJDBC();

        int ch;

        do {
            System.out.println("\n1.Add");
            System.out.println("2.Show");
            System.out.println("3.Update");
            System.out.println("4.Delete");
            System.out.println("5.Exit");

            System.out.print("Choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1: obj.addRecord(); break;
                case 2: obj.showRecords(); break;
                case 3: obj.updateRecord(); break;
                case 4: obj.deleteRecord(); break;
            }

        } while (ch != 5);
    }
}


