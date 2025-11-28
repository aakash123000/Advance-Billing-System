package controller;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import util.Generatebarcode;

public class CustomerController implements Initializable {
    @FXML
    private ImageView logoImage;
    @FXML
    private TextField addCusId;
    @FXML
    private TextField addCusName;
    @FXML
    private TextField addCusEmail;
    @FXML
    private TextField addCusPhone;
    @FXML
    private TextField addCusDiscount;
    @FXML
    private TextField addCusAddress;
    @FXML
    private TableView<model.Customermodel> customerTable;
    @FXML
    private TableColumn<model.Customermodel,String> colCusId;
    @FXML
    private TableColumn<model.Customermodel, String> colCusName;
    @FXML
    private TableColumn<model.Customermodel, String> colCusEmail;
    @FXML
    private TableColumn<model.Customermodel, String> colCusPhone;
    @FXML
    private TableColumn<model.Customermodel, Double> colCusDiscount;
    @FXML
    private TableColumn<model.Customermodel, String> colCusAddress;

    
    @Override
    public void initialize(URL url, ResourceBundle rb)
    {
        Random random = new Random();
        int id = 1000 + random.nextInt(90000); // 1000-9999
        String empid = "Cus_"+Integer.toString(id);
        addCusId.setText(String.valueOf(empid));
        
        
        colCusId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCusName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCusEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colCusPhone.setCellValueFactory(new PropertyValueFactory<>("phonenumber"));
        colCusDiscount.setCellValueFactory(new PropertyValueFactory<>("discount"));
        colCusAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
      }
    
    @FXML
    private void addCustomer(ActionEvent event) throws ClassNotFoundException, SQLException, IOException, Exception 
    {
        
        model.Customermodel mo = new model.Customermodel();
        String id = addCusId.getText();
        String name = addCusName.getText();
        String email = addCusEmail.getText();
        String pnumber = addCusPhone.getText();
        String dis = addCusDiscount.getText();
        String address = addCusAddress.getText();
        
        if(id.isEmpty() || name.isEmpty() || email.isEmpty() || pnumber.isEmpty() || address.isEmpty())
        {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Invalid Input");
            al.setHeaderText("Empty Fields Detected");
            al.setContentText("Must have Customer All details...");
            al.showAndWait();
            return;
        }
        //Type casting
        double discount = Double.parseDouble(dis);
        mo.setId(id);
        mo.setName(name);
        mo.setEmail(email);
        mo.setPhonenumber(pnumber);
        mo.setDiscount(discount);
        mo.setAddress(address);
        boolean res = false;
        
        res = dao.Customerdao.addcustomer(mo);
        if(res)
        {
            util.Generateqrcode obj = new util.Generateqrcode();
            obj.generateqrcode(id, name , email);
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setTitle("Sucessfully Added");
            al.setContentText("Sucessfully added Customer Details...");
            al.showAndWait();
            return;
        }
        else
        {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Somthing invalid");
            al.setContentText("Error");
            al.showAndWait();
        }
        
        
        addCusId.clear();
        addCusName.clear();
        addCusEmail.clear();
        addCusPhone.clear();
        addCusDiscount.clear();
        addCusAddress.clear();
    }
    @FXML
    private void showAllCustomers(ActionEvent event) throws ClassNotFoundException, SQLException
    {
        dao.Customerdao obj = new dao.Customerdao();
        List<model.Customermodel> list = obj.showall();
        ObservableList<model.Customermodel> obList = FXCollections.observableArrayList(list);
        customerTable.setItems(obList);
    }
}