
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Cusbillreportmodel;
import util.dbconnection;

public class Cusbillreportdao {

    public void topcus(Cusbillreportmodel mo) throws ClassNotFoundException, SQLException
    {
       Connection con = dbconnection.getconnection();
       PreparedStatement pstm = con.prepareStatement("insert  into cusbillreport values(?,?,?,?,?,?)");
       pstm.setString(1,mo.getBillno());
       pstm.setString(2,mo.getDate());
       pstm.setString(3,mo.getCusid());
       pstm.setString(4,mo.getCusname());
       pstm.setDouble(5,mo.getSubtotal());
       pstm.setDouble(6,mo.getGranttotal());
       pstm.executeUpdate();
    }
    
    public ArrayList<Cusbillreportmodel> getTopCustomers(Cusbillreportmodel mo) throws ClassNotFoundException, SQLException 
    {

        Connection con = dbconnection.getconnection();

        String sql = "SELECT * FROM cusbillreport " +
                     "WHERE billdate BETWEEN ? AND ? " +
                     "ORDER BY granttotal DESC";

        PreparedStatement pstm = con.prepareStatement(sql);
        pstm.setString(1, mo.getStartdate()); 
        pstm.setString(2, mo.getEnddate());  
        ResultSet rs = pstm.executeQuery();
        
        ArrayList<Cusbillreportmodel> al = new ArrayList();
        while(rs.next())
        {
            model.Cusbillreportmodel temp = new model.Cusbillreportmodel();
            temp.setBillno(rs.getString(1));
            temp.setDate(rs.getString(2));
            temp.setCusid(rs.getString(3));
            temp.setCusname(rs.getString(4));
            temp.setSubtotal(rs.getDouble(5));
            temp.setGranttotal(rs.getDouble(6));
            al.add(temp);
        }
        return al;
}

}
