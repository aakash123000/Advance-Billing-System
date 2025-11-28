package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Reportmodel;
import util.dbconnection;

public class Reportdao {
    
    public ArrayList<Reportmodel> showreport(Reportmodel mo) throws ClassNotFoundException, SQLException
{
    Connection con = dbconnection.getconnection();
    PreparedStatement pstm = con.prepareStatement(
        "select billdate,billid,billrole,productid,productname,qty,rate,cusid,cusname,totalamount,payment " +
        "from bill where billdate between ? and ?"
    );
    pstm.setString(1, mo.getStartdate());
    pstm.setString(2, mo.getEnddate());
    ResultSet rs = pstm.executeQuery();
    
    ArrayList<Reportmodel> al = new ArrayList<>();
    
    while(rs.next())
    {
        Reportmodel r = new Reportmodel();

        r.setDate(rs.getString(1));
        r.setBillid(rs.getString(2));
        r.setRole(rs.getString(3));
        r.setProductid(rs.getString(4));
        r.setName(rs.getString(5));
        r.setQty(rs.getString(6));
        r.setRate(rs.getDouble(7));
        r.setCusid(rs.getString(8));
        r.setCusname(rs.getString(9));
        r.setTotalamt(rs.getDouble(10));
        r.setPayment(rs.getString(11));

        al.add(r);
    }
    return al;
}

}
