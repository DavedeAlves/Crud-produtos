package dao;

import db.DB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ListDao {

    private static Connection conn = null;
    private static Statement st = null;
    private static ResultSet rs = null;

    public static void ListDados(){
        try {
            conn = DB.getConnection();
            st = conn.createStatement();

            rs = st.executeQuery("SELECT * FROM product");
            while (rs.next()){
                System.out.println(rs.getInt("id") + ", " + rs.getString("name") + ", " + rs.getDouble("price") + ", " + rs.getInt("quantity"));
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
            DB.closeConnection();
        }
    }

}
