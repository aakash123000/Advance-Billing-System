
package service;

import java.io.IOException;
import util.Generatebarcode;
import dao.Productdao;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Productmodel;


public class Productservice {
   
     private Productdao obj = new Productdao();
     private model.Productmodel mo = new model.Productmodel();
     
    public boolean addproduct(String  proid ,String proname ,String proquantity ,String proprice) throws IOException, ClassNotFoundException, SQLException
    {
          //type casting
         double Proprice = Double.parseDouble(proprice);
         int proqty =Integer.parseInt(proquantity);
          //call generatebarcode function
         Generatebarcode.barcodegenerater(proid,proname);
         mo.setProid(proid);
         mo.setProname(proname);
         mo.setProquantity(proqty);
         mo.setProprice(Proprice);
         
         int prorate = Integer.parseInt(proprice);
         mo.setTotalamt(proqty*prorate);
         return obj.addproduct(mo);
    }
 
    public ArrayList<Productmodel> updatepro(String proid) throws SQLException, ClassNotFoundException
    {
        model.Productmodel mo = new model.Productmodel();
        mo.setProid(proid);
        ArrayList<Productmodel> al = obj.ubdatepro(mo);
        
        return al;
    }
    public boolean updateinsert(String id,String name,String proqty,String proprice) throws ClassNotFoundException, SQLException
    {
        int qty = Integer.parseInt(proqty);
        double price = Double.parseDouble(proprice);
        
        mo.setProid(id);
        mo.setProname(name);
        mo.setProquantity(qty);
        mo.setProprice(price);
        int prorate = (int) price;
        mo.setTotalamt(qty*prorate);
        
        return obj.addupdatepro(mo);
    }
   
}