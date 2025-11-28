
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Productmodel;
import util.dbconnection;

public class Productdao 
{
    
    public boolean addproduct(Productmodel pmo) throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("insert into product values(?,?,?,?,?)");
        pstm.setString(1,pmo.getProid());
        pstm.setString(2,pmo.getProname());
        pstm.setInt(3,pmo.getProquantity());
        pstm.setDouble(4,pmo.getProprice());
        pstm.setDouble(5,pmo.getTotalamt());
        
        return 0 < pstm.executeUpdate();
    }

    public  ArrayList<Productmodel> ubdatepro(Productmodel mo) throws SQLException, ClassNotFoundException 
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("select productname, productquantity, productprice from product where productid = ?");
        pstm.setString(1,mo.getProid());
        ResultSet rs = pstm.executeQuery();
        
        ArrayList<Productmodel> al = new ArrayList();
        
        while(rs.next())
        {
            Productmodel temp = new Productmodel();
            temp.setProname(rs.getString(1));
            temp.setProquantity(rs.getInt(2));
            temp.setProprice(rs.getDouble(3));
            al.add(temp);
            
        }
        return al;
    }
    public boolean addupdatepro(Productmodel mo) throws ClassNotFoundException, SQLException
    {
 
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("update product set productname = ?, productquantity = ?, productprice = ?, totalamt = ? where productid = ? ");
        pstm.setString(1,mo.getProname());
        pstm.setInt(2,mo.getProquantity());
        pstm.setDouble(3,mo.getProprice());
        pstm.setDouble(4,mo.getTotalamt());
        pstm.setString(5,mo.getProid());
        return 0 < pstm.executeUpdate();
    }
    public ArrayList<Productmodel> showbyid(Productmodel mo) throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("select * from product where productid = ?");
        pstm.setString(1,mo.getProid());
        ResultSet rs = pstm.executeQuery();
        
        ArrayList<Productmodel> al = new ArrayList();
        while(rs.next())
        {
            mo.setProid(rs.getString(1));
            mo.setProname(rs.getString(2));
            mo.setProquantity(rs.getInt(3));
            mo.setProprice(rs.getDouble(4));
            mo.setTotalamt(rs.getDouble(5));
            al.add(mo);
        }
        return al;
    }
    public ArrayList<Productmodel> showall() throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("select * from product");
        ResultSet rs = pstm.executeQuery();
        ArrayList<Productmodel> al = new ArrayList();
        while(rs.next())
        {
            model.Productmodel mo = new model.Productmodel();
            mo.setProid(rs.getString(1));
            mo.setProname(rs.getString(2));
            mo.setProquantity(rs.getInt(3));
            mo.setProprice(rs.getDouble(4));
            mo.setTotalamt(rs.getDouble(5));
            al.add(mo);
        }
        return al;
    }
    public double gettotalvalue() throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("select sum(totalamt) from product");
        ResultSet rs = pstm.executeQuery();
        Productmodel mo = new Productmodel();
        
        while(rs.next())
        {
            mo.setTotalamt(rs.getDouble(1));
        }
        return mo.getTotalamt();
    }
    
    public ArrayList<Productmodel> billshowbyid(String productId) throws ClassNotFoundException, SQLException 
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement(
                "SELECT productid, productname, productprice FROM product WHERE productid = ?");
        pstm.setString(1, productId);
        ResultSet rs = pstm.executeQuery();
        
        ArrayList<Productmodel> al = new ArrayList<>();

        while (rs.next()) {
            Productmodel mo = new Productmodel();
            mo.setProid(rs.getString(1));       // productid
            mo.setProname(rs.getString(2));     // productname
            mo.setProquantity(1);               // default quantity = 1
            mo.setProprice(rs.getDouble(3));    // productprice
            mo.setTotalamt(mo.getProprice() * mo.getProquantity());  // total amount
            al.add(mo);
        }
        
        quantitydec(productId);
        quantity(productId);
        return al;
    }
    public  static void quantitydec(String productId) throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("UPDATE product SET productquantity = productquantity - 1 WHERE productid = ? AND productquantity > 0;");
        pstm.setString(1, productId);
        pstm.executeUpdate();
    }
    public static void quantity(String id) throws ClassNotFoundException, SQLException
    {

        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("select productquantity from product where productid = ?");
        pstm.setString(1, id);
        ResultSet rs = pstm.executeQuery();
        while(rs.next())
        {
            int quantity = rs.getInt(1);
            
            if(quantity <= 10)
            {
                util.Productaddmailsend.productaddmail(id);
            }
        }
    }
    public static void truncate() throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("truncate billslip");
        pstm.executeUpdate();
    }
}
