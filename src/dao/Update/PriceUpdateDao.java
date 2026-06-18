package dao.Update;

import db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PriceUpdateDao {

    private static Connection conn = null;
    private static PreparedStatement st = null;

    public static void PriceUpdate(Integer id, Double priceUpdate){
        try {
            conn = DB.getConnection();

            st = conn.prepareStatement(
                    "UPDATE product "
                            + "SET price = ? "
                            + "WHERE "
                            + "(id = ?)");

            st.setDouble(1, priceUpdate);
            st.setInt(2, id);

            st.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            DB.closeStatement(st);
            DB.closeConnection();
        }
    }
}
