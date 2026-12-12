package hospital;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewDoctor {

    public static void displayDoctors() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM doctor");

            System.out.println("\nDoctor Records\n");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("doctor_id") + " "
                        + rs.getString("doctor_name") + " "
                        + rs.getString("specialization") + " "
                        + rs.getString("contact"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}