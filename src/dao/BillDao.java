package dao;

import model.Billmodel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import util.dbconnection;

public class BillDao {

    // Insert new bill
   public static void insertbill(Billmodel b) throws ClassNotFoundException, SQLException {
    String sql = "INSERT INTO bill(billid, billdate, billrole, productid, productname, qty, rate, cusid, cusname, gst, totalamount, payment) "
               + "VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";

    Connection con = dbconnection.getconnection();
    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, b.getBillid());
    ps.setString(2, b.getBilldate());
    ps.setString(3, b.getBillrole());
    ps.setString(4, b.getProductid());
    ps.setString(5, b.getProductname());
    ps.setString(6, b.getQty());
    ps.setDouble(7, b.getRate());
    ps.setString(8, b.getCusid());
    ps.setString(9, b.getCusname());
    ps.setDouble(10, b.getGst());
    ps.setDouble(11, b.getTotalamount());
    ps.setString(12, b.getPayment());  // <-- last parameter

    ps.executeUpdate();
}

}
