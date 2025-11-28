
package controller;

import com.google.zxing.NotFoundException;
import dao.Employemanagmentdao;
import dao.Productdao;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import service.Productservice;
import util.Generatebarcode;
import model.Productmodel;
import util.Scanbarcode;
import static util.producteditscan.scanOnce;


public class ProductController implements Initializable {
    @FXML
    private TextField addId;
    @FXML
    private TextField addName;
    @FXML
    private TextField addQty;
    @FXML
    private TextField addPrice;
    @FXML
    private TextField editName;
    @FXML
    private TextField editQty;
    @FXML
    private TextField editPrice;
    @FXML
    private TextField searchId;
    @FXML
    private TableView<model.Productmodel> productTable;
    @FXML
    private TableColumn<model.Productmodel, String> colId;
    @FXML
    private TableColumn<model.Productmodel, String> colName;
    @FXML
    private TableColumn<model.Productmodel, Integer> colQty;
    @FXML
    private TableColumn<model.Productmodel, Double> colPrice;
    @FXML
    private TableColumn<model.Productmodel,Double> coltotalPrice;
    @FXML
    private TextField totalvalue;
    @FXML
    private TableView<model.Productmodel> allproductTable;
    @FXML
    private TableColumn<model.Productmodel, String> allcolId;
    @FXML
    private TableColumn<model.Productmodel, String> allcolName;
    @FXML
    private TableColumn<model.Productmodel, Integer> allcolQty;
    @FXML
    private TableColumn<model.Productmodel, Double> allcolPrice;
    @FXML
    private TableColumn<model.Productmodel, Double> allcoltotalPrice;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        //single details
        colId.setCellValueFactory(new PropertyValueFactory<>("proid"));
        colName.setCellValueFactory(new PropertyValueFactory<>("proname"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("proquantity"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("proprice"));
        coltotalPrice.setCellValueFactory(new PropertyValueFactory<>("totalamt"));
        
        //show full product lists
        allcolId.setCellValueFactory(new PropertyValueFactory<>("proid"));
        allcolName.setCellValueFactory(new PropertyValueFactory<>("proname"));
        allcolQty.setCellValueFactory(new PropertyValueFactory<>("proquantity"));
        allcolPrice.setCellValueFactory(new PropertyValueFactory<>("proprice"));
        allcoltotalPrice.setCellValueFactory(new PropertyValueFactory<>("totalamt"));
        
        totalvalue.setEditable(false);
    }    

    @FXML
    private void addProduct(ActionEvent event) throws IOException, ClassNotFoundException, SQLException 
    {
        String proid = addId.getText();
        String proname = addName.getText();
        String proquantity = addQty.getText();
        String proprice = addPrice.getText();
        
        boolean saved = false;
        if(proid.isEmpty() || proname.isEmpty() || proquantity.isEmpty() || proprice.isEmpty())
        {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Invalid Input");
            al.setHeaderText("Empty Fields Detected");
            al.setContentText("Must have  Produc ID, Name, Quantity, Price");
            al.showAndWait();
            return;
        }else
        {
            Productservice service = new Productservice();
            saved = service.addproduct(proid, proname, proquantity, proprice);
        }
        if(saved) 
        {
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setTitle("Product added");
            al.setHeaderText("Product Added Sucessfully...");
            al.showAndWait();
            addId.clear();
            addName.clear();
            addQty.clear();
            addPrice.clear();
        }
        else 
        {
        Alert al = new Alert(Alert.AlertType.ERROR);
        al.setTitle("Invalid Input");
        al.setHeaderText("Product doesn't added");
        al.setContentText("Somthing else");
        al.showAndWait();
        }
    }

    @FXML
    private void ScaneditProduct(ActionEvent event)  {
      try{
          
      String res = scanOnce();
      Productservice obj = new Productservice();
      ArrayList<Productmodel> list = obj.updatepro(res);
      Productmodel p = list.get(0); 
        if(list.isEmpty())
        {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Product Not Found");
            alert.setHeaderText(null);
            alert.setContentText("No product found for scanned barcode: " + res);
            alert.showAndWait();
            return;
        }
        editName.setText(p.getProname());
        int qty = p.getProquantity();
        editQty.setText(Integer.toString(qty));
        double rate = p.getProprice();
        String price = Double.toString(rate);
        editPrice.setText(price);
      }
      catch(SQLException e)
      {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Database Error");
        alert.setHeaderText(null);
        alert.setContentText("SQL Error: " + e.getMessage());
        alert.showAndWait();
      }
      catch(ClassNotFoundException c)
      {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText("Driver not found: " + c.getMessage());
        alert.showAndWait();
        return;
      }
    }
    @FXML
    private void editProduct(ActionEvent event) 
    {
       String id = scanOnce();
       String name = editName.getText();
       String qty = editQty.getText();
       String price = editPrice.getText();
       
       boolean updated = false;
       
       if(id.isEmpty() || name.isEmpty() || qty.isEmpty() || price.isEmpty())
        {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Invalid Input");
            al.setHeaderText("Empty Fields Detected");
            al.setContentText("Must have  Produc ID, Name, Quantity, Price");
            al.showAndWait();
            return;
        }else
        {
            Productservice service = new Productservice();
           try {
                try {
                    updated = service.updateinsert(id, name, qty, price);
                } catch (ClassNotFoundException ex) {
                    Alert al = new Alert(Alert.AlertType.ERROR);
                    al.setTitle("Invalid Input");
                    al.setHeaderText("Empty Fields Detected");
                    al.setContentText("Must have  Produc ID, Name, Quantity, Price");
                    al.showAndWait();
            return;
                }
           } catch (SQLException ex) {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Invalid Input");
            al.setHeaderText("Empty Fields Detected");
            al.setContentText("Must have  Produc ID, Name, Quantity, Price");
            al.showAndWait();
            return;
           }
        }
       if(updated) 
        {
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setTitle("Product updated");
            al.setHeaderText("Product updated Sucessfully...");
            al.showAndWait();
            editName.clear();
            editQty.clear();
            editPrice.clear();
        }
        else 
        {
        Alert al = new Alert(Alert.AlertType.ERROR);
        al.setTitle("Invalid Input");
        al.setHeaderText("Product doesn't updated");
        al.setContentText("Somthing else");
        al.showAndWait();
        }
    }

    @FXML
    private void showProductById(ActionEvent event) throws ClassNotFoundException, SQLException 
    {
        String id = searchId.getText();
        if (id.isEmpty()) 
        {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText(null);
            alert.setContentText("Please enter Product ID!");
            alert.show();
            return;
        }
        model.Productmodel mo = new model.Productmodel();
        mo.setProid(id);
        dao.Productdao obj = new dao.Productdao();
        List<model.Productmodel> list = obj.showbyid(mo);
        if (list == null || list.isEmpty()) 
        {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Product Not Found");
            alert.setHeaderText(null);
            alert.setContentText("No product found with ID: " + id);
            alert.show();
            return;
        }
        ObservableList<model.Productmodel> obList = FXCollections.observableArrayList(list);
        productTable.setItems(obList);
        searchId.clear();
    }

    @FXML
    private void showAllProducts(ActionEvent event) throws ClassNotFoundException, SQLException 
    {
        dao.Productdao obj = new dao.Productdao();
        List<model.Productmodel> list = obj.showall();
        ObservableList<model.Productmodel> obList = FXCollections.observableArrayList(list);
        allproductTable.setItems(obList);
    }

    @FXML
    private void gettotalvalue(ActionEvent event) throws ClassNotFoundException, SQLException
    {
        Productdao obj = new Productdao();
        double totalamt = obj.gettotalvalue();
        String amt =  Double.toString(totalamt);
        totalvalue.setText(amt);
    }
}