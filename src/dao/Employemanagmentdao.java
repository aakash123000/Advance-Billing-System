
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Employemanagmantmodel;
import util.dbconnection;

public class Employemanagmentdao {
    
    public static boolean addemploye(model.Employemanagmantmodel mo) throws ClassNotFoundException, SQLException
    {
                
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("insert into employe values (?,?,?,?)");
        pstm.setString(1,mo.getEmpId());
        pstm.setString(2,mo.getEmpName());
        pstm.setString(3,mo.getEmpMailId());
        pstm.setString(4,mo.getEmpPassword());
        
        return 0 < pstm.executeUpdate();
    }
    
    public static int deleteemploye(model.Employemanagmantmodel mo) throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("delete from employe where empid = ? ");
        pstm.setString(1,mo.getEmpId());
        return pstm.executeUpdate();
    }
    
    public static ArrayList updateemploye(model.Employemanagmantmodel mo) throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("select * from employe where empid = ?");
        pstm.setString(1,mo.getEmpId());
        ResultSet rs = pstm.executeQuery();
        
        ArrayList<model.Employemanagmantmodel> al=new ArrayList();
        while(rs.next())
        {
        mo.setEmpId(rs.getString(1)); 
        mo.setEmpName(rs.getString(2));
        mo.setEmpMailId(rs.getString(3));
        mo.setEmpPassword(rs.getString(4));
        al.add(mo);
        }
        return al;
    }
    public static int updateinsertemploye(model.Employemanagmantmodel mo) throws ClassNotFoundException, SQLException
    {
        Connection con = dbconnection.getconnection();
        PreparedStatement pstm = con.prepareStatement("update employe set empname = ?,empmailid = ?,emppassword = ? where empid = ?");
        pstm.setString(1,mo.getEmpName());
        pstm.setString(2,mo.getEmpMailId());
        pstm.setString(3,mo.getEmpPassword());
        pstm.setString(4,mo.getEmpId());
        return pstm.executeUpdate();
    }
    public static List<Employemanagmantmodel> showall() throws SQLException, ClassNotFoundException
    {
         List<model.Employemanagmantmodel> list = new ArrayList<>();
         Connection con = dbconnection.getconnection();
         PreparedStatement ps = con.prepareStatement("select * from employe");
         ResultSet rs = ps.executeQuery();
         
         while (rs.next()) {
            model.Employemanagmantmodel mo = new model.Employemanagmantmodel();
            mo.setEmpId(rs.getString("empid"));
            mo.setEmpName(rs.getString("empname"));
            mo.setEmpMailId(rs.getString("empmailid"));
            mo.setEmpPassword(rs.getString(4));
            list.add(mo);
          }
        return list;
    }
}
