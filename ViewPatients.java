package hospital;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewPatients {

    public static void displayPatients() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM patient");

            System.out.println("\nPatient Records\n");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("patient_id") + " "
                        + rs.getString("name") + " "
                        + rs.getInt("age") + " "
                        + rs.getString("gender") + " "
                        + rs.getString("disease") + " "
                        + rs.getString("contact"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}