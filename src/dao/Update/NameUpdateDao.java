package dao.Update;

import db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class NameUpdateDao {

    private static Connection conn = null;
    private static PreparedStatement st = null;

    public static void NameUpdate(Integer id, String nameUpdate){
        try {
            conn = DB.getConnection();

            st = conn.prepareStatement(
                    "UPDATE product "
                    + "SET name = ? "
                    + "WHERE "
                    + "(id = ?)");

            st.setString(1, nameUpdate);
            st.setInt(2, id);

            st.executeUpdate();
            System.out.println("Alterado com sucesso!");
        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            DB.closeStatement(st);
            DB.closeConnection();
        }
    }

}
