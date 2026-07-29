package service;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginService {

    public boolean validateAdminLogin(String username, String password) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=? AND role='ADMIN'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            boolean isValid = rs.next();

            rs.close();
            ps.close();
            con.close();

            return isValid;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}