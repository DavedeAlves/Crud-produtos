package dao;

import db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteDao {

        private static Connection conn = null;
        private static PreparedStatement st = null;

        public static void DeleteDados(Integer id){
            try {
                conn = DB.getConnection();

                st = conn.prepareStatement(
                        "DELETE FROM product "
                        + "WHERE "
                        + "Id = ?");

                st.setInt(1, id);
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
