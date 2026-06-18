package dao;

import db.DB;
import entities.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertDao {

    private static Connection conn = null;
    private static PreparedStatement st = null;

    public static void insertDados(Product prod){
        try {
            conn = DB.getConnection();

            st = conn.prepareStatement(
                    "INSERT INTO product "
                    + "(name, price, quantity) "
                    + "VALUES "
                    + "(?, ?, ?)");

            st.setString(1, prod.getName());
            st.setDouble(2, prod.getPrice());
            st.setInt(3, prod.getQuantity());

            st.executeUpdate();

        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DB.closeStatement(st);
            DB.closeConnection();
        }

    }

}
