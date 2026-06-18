package dao.Update;

import db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class QuantityUpdateDao {

    private static Connection conn = null;
    private static PreparedStatement st = null;

    public static void QuantityUpdate(Integer id, int quantityUpdate){
        try {
            conn = DB.getConnection();

            st = conn.prepareStatement(
                    "UPDATE product "
                            + "SET quantity = ? "
                            + "WHERE "
                            + "(id = ?)");

            st.setInt(1, quantityUpdate);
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
