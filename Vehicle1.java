package connection;

import java.sql.*;
import java.util.Scanner;

public class Vehicle1 {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/vehicles";
        String user = "root";
        String password = "2005";

        Connection con = DriverManager.getConnection(url, user, password);

        System.out.println("Connection Successful");

        while (true) {

            System.out.println("\n===== VEHICLE CRUD MENU =====");
            System.out.println("1. Insert Vehicle");
            System.out.println("2. Get All Vehicles");
            System.out.println("3. Get Vehicle By ID");
            System.out.println("4. Get Vehicle By Brand");
            System.out.println("5. Update Vehicle");
            System.out.println("6. Delete Vehicle");
            System.out.println("0. Exit");

            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();

            switch (choice) {
            case 1:

                System.out.print("Enter Vehicle ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Brand: ");
                String brand = sc.nextLine();

                System.out.print("Enter Price: ");
                int price = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO Vehicle VALUES(?,?,?)");

                ps.setInt(1, id);
                ps.setString(2, brand);
                ps.setInt(3, price);

                int insert = ps.executeUpdate();

                System.out.println(insert + " Row Inserted");

                break;

            // GET ALL
            case 2:

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery("SELECT * FROM Vehicle");

                while (rs.next()) {

                    System.out.println(
                            rs.getInt("id") + " "
                            + rs.getString("brand") + " "
                            + rs.getInt("price"));
                }

                break;

            case 3:

                System.out.print("Enter Vehicle ID: ");
                int vehicleId = sc.nextInt();

                PreparedStatement ps1 = con.prepareStatement(
                        "SELECT * FROM Vehicle WHERE id=?");

                ps1.setInt(1, vehicleId);

                ResultSet rs1 = ps1.executeQuery();

                if (rs1.next()) {

                    System.out.println("ID : " + rs1.getInt("id"));
                    System.out.println("Brand : " + rs1.getString("brand"));
                    System.out.println("Price : " + rs1.getInt("price"));

                } else {

                    System.out.println("Vehicle Not Found");
                }

                break;

           
            case 4:

                sc.nextLine();

                System.out.print("Enter Brand: ");
                String vehicleBrand = sc.nextLine();

                PreparedStatement ps2 = con.prepareStatement(
                        "SELECT * FROM Vehicle WHERE brand=?");

                ps2.setString(1, vehicleBrand);

                ResultSet rs2 = ps2.executeQuery();

                boolean found = false;

                while (rs2.next()) {

                    found = true;

                    System.out.println(
                            rs2.getInt("id") + " "
                            + rs2.getString("brand") + " "
                            + rs2.getInt("price"));
                }

                if (!found) {

                    System.out.println("No Vehicle Found");
                }

                break;

            
            case 5:

                System.out.print("Enter Vehicle ID: ");
                int updateId = sc.nextInt();

                System.out.print("Enter New Price: ");
                int newPrice = sc.nextInt();

                PreparedStatement ps3 = con.prepareStatement(
                        "UPDATE Vehicle SET price=? WHERE id=?");

                ps3.setInt(1, newPrice);
                ps3.setInt(2, updateId);

                int update = ps3.executeUpdate();

                if (update > 0) {

                    System.out.println("Vehicle Updated Successfully");

                } else {

                    System.out.println("Vehicle Not Found");
                }

                break;

            // DELETE
            case 6:

                System.out.print("Enter Vehicle ID: ");
                int deleteId = sc.nextInt();

                PreparedStatement ps4 = con.prepareStatement(
                        "DELETE FROM Vehicle WHERE id=?");

                ps4.setInt(1, deleteId);

                int delete = ps4.executeUpdate();

                if (delete > 0) {

                    System.out.println("Vehicle Deleted Successfully");

                } else {

                    System.out.println("Vehicle Not Found");
                }

                break;

            case 0:

                con.close();
                sc.close();

                System.out.println("Thank You...");
                System.exit(0);

                break;

            default:

                System.out.println("Invalid Choice");
            }
        }
    }
}