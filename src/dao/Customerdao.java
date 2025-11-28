package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Customermodel;
import model.Employemanagmantmodel;
import model.Productmodel;
import util.dbconnection;
public class Customerdao {
    
   public static boolean addcustomer(Customermodel mo) throws ClassNotFoundException, SQLException
   {
       Connection con = dbconnection.getconnection();
       PreparedStatement pstm = con.prepareStatement("insert into customer values(?,?,?,?,?,?)");
       pstm.setString(1,mo.getId());
       pstm.setString(2,mo.getName());
       pstm.setString(3,mo.getEmail());
       pstm.setString(4,mo.getPhonenumber());
       pstm.setDouble(5,mo.getDiscount());
       pstm.setString(6,mo.getAddress());
       return 0 < pstm.executeUpdate();
   }
   
   public List<Customermodel> showall() throws ClassNotFoundException, SQLException
   {
       Connection con = dbconnection.getconnection();
       PreparedStatement pstm = con.prepareStatement("select * from customer");
       List<model.Customermodel> list = new ArrayList<>();
         
         ResultSet rs = pstm.executeQuery();
         
         while (rs.next()) {
            model.Customermodel mo = new model.Customermodel();
            mo.setId(rs.getString(1));
            mo.setName(rs.getString(2));
            mo.setEmail(rs.getString(3));
            mo.setPhonenumber(rs.getString(4));
            mo.setDiscount(rs.getDouble(5));
            mo.setAddress(rs.getString(6));
            list.add(mo);
          }
        return list;
   }
   public Customermodel scancus(String id) throws ClassNotFoundException, SQLException 
   {
    Connection con = dbconnection.getconnection();
    String sql = "SELECT customerid, customername, customeremail, customernumber, customerdiscount "
               + "FROM customer WHERE customerid = ?";
    
    PreparedStatement pstm = con.prepareStatement(sql);
    pstm.setString(1, id);

    ResultSet rs = pstm.executeQuery();

    if (rs.next()) {
        Customermodel mo = new Customermodel();
        mo.setId(rs.getString("customerid"));
        mo.setName(rs.getString("customername"));
        mo.setEmail(rs.getString("customeremail"));
        mo.setPhonenumber(rs.getString("customernumber"));
        mo.setDiscount(rs.getDouble("customerdiscount"));
        return mo;
    }

    return null; // if not found
}
}