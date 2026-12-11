package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddDoctor {

    public static void addDoctor(String name,
                                 String specialization,
                                 String contact) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO doctor(doctor_name,specialization,contact) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, contact);

            ps.executeUpdate();

            System.out.println("Doctor Added Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}