package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddPatient {

    public static void addPatient(String name, int age,
                                  String gender,
                                  String disease,
                                  String contact) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "INSERT INTO patient(name,age,gender,disease,contact) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, disease);
            ps.setString(5, contact);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Patient Added Successfully");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}