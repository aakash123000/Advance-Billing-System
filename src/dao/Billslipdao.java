package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.Billslipmodel;
import util.dbconnection;

public class Billslipdao {

    public void slip(Billslipmodel mo) throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();

        String sql = "INSERT INTO billslip (proid, proname, qty, rate, gst, total) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement pstm = con.prepareStatement(sql);

        pstm.setString(1, mo.getProid());
        pstm.setString(2, mo.getProname());
        pstm.setString(3, mo.getQty());
        pstm.setDouble(4, mo.getRate());
        pstm.setDouble(5, mo.getGst());
        pstm.setDouble(6, mo.getTotal());

        pstm.executeUpdate();
    }
}

