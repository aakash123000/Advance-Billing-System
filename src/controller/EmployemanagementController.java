
package controller;

import dao.Employemanagmentdao;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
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
import javafx.scene.input.MouseEvent;
import static sun.net.www.MimeTable.loadTable;

public class EmployemanagementController implements Initializable {
    @FXML
    private ImageView logoImage;
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtEmail;
    @FXML
    private TableView<model.Employemanagmantmodel> tableCashiers;
    @FXML
    private TableColumn<model.Employemanagmantmodel,String> colId;
    @FXML
    private TableColumn<model.Employemanagmantmodel, String> colName;
    @FXML
    private TableColumn<model.Employemanagmantmodel,String> colEmail;
    @FXML
    private TableColumn<model.Employemanagmantmodel,String> colPassword;
    @FXML
    private TextField deleteTxtId;
    @FXML
    private TextField edittxtId;
    @FXML
    private TextField edittxtName;
    @FXML
    private TextField edittxtEmail;
    @FXML
    private TextField enterid;
    @FXML
    private TextField txtPassword;
    @FXML
    private TextField edittxtPassword;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Random random = new Random();
        int id = 1000 + random.nextInt(9000); // 1000-9999
        String empid = "Emp_"+Integer.toString(id);
        txtId.setText(String.valueOf(empid));
        
        colId.setCellValueFactory(new PropertyValueFactory<>("empId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("empName"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("empMailId"));
        colPassword.setCellValueFactory(new PropertyValueFactory<>("empPassword"));

        try {
            loadTable();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }    

    @FXML
    private void addCashier(ActionEvent event) throws ClassNotFoundException
    {
    model.Employemanagmantmodel mo = new model.Employemanagmantmodel();
        
    String id = txtId.getText().trim();
    String name = txtName.getText().trim();
    String email = txtEmail.getText().trim();
    String pass = txtPassword.getText().trim();
    
    if(id.isEmpty() || name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
        Alert al = new Alert(Alert.AlertType.ERROR);
        al.setTitle("Invalid Input");
        al.setHeaderText("Empty Fields Detected");
        al.setContentText("Must have Employee ID, Name, Email, Password");
        al.showAndWait();
        return;
    }
    
    mo.setEmpId(id);
    mo.setEmpName(name);
    mo.setEmpMailId(email);
    mo.setEmpPassword(pass);
    boolean saved = false;
    try {
         saved = Employemanagmentdao.addemploye(mo);
    } catch (SQLException ex) {
        Alert al = new Alert(Alert.AlertType.WARNING);
        al.setTitle("Database Error");
        al.setContentText("Give different Id or Text Name or Email");
        al.showAndWait();
        return;
    }
    if(saved)
    {
        Alert al = new Alert(Alert.AlertType.INFORMATION);
        al.setTitle("Sucessfully Added");
        al.setContentText("Sucessfully added Employee ID, Name, Email, Password");
        al.showAndWait();
    txtId.clear();
    txtName.clear();
    txtEmail.clear();
    txtPassword.clear();
        return;
    }
    
    }
    
    @FXML
    private void deleteCashier(ActionEvent event) throws ClassNotFoundException, SQLException 
    {
        String id = deleteTxtId.getText().trim();
        if(id.isEmpty()) 
        {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Invalid Input");
            al.setHeaderText("Employee ID Required");
            al.setContentText("Please enter Employee ID to delete.");
            al.showAndWait();
            return;
        }
          model.Employemanagmantmodel mo = new model.Employemanagmantmodel();
          mo.setEmpId(id);
          int result = Employemanagmentdao.deleteemploye(mo); 
          deleteTxtId.clear();

        if(result > 0) {
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setTitle("Success");
            al.setHeaderText("Deleted Successfully");
            al.setContentText("Employee record removed.");
            al.showAndWait();
        } else {
            Alert al = new Alert(Alert.AlertType.WARNING);
            al.setTitle("Not Found");
            al.setHeaderText("No Employee Found");
            al.setContentText("Invalid Employee ID!");
            al.showAndWait();
        }
    }
    @FXML
    private void enterid(ActionEvent event) throws ClassNotFoundException, SQLException
    {
        model.Employemanagmantmodel mo = new model.Employemanagmantmodel();
        String id = enterid.getText();
        mo.setEmpId(id);
        Employemanagmentdao.updateemploye(mo);  
        
        if(id.isEmpty())
        {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Invalid Input");
            al.setHeaderText("Empty Fields Detected");
            al.setContentText("Must have Employee ID");
            al.showAndWait();
            return;
        }
       ArrayList<model.Employemanagmantmodel> al=Employemanagmentdao.updateemploye(mo);
       for(model.Employemanagmantmodel temp : al)
       {
         edittxtId.setText(temp.getEmpId());
         edittxtName.setText(temp.getEmpName());
         edittxtEmail.setText(temp.getEmpMailId());
         edittxtPassword.setText(temp.getEmpPassword());
       }
       enterid.clear();
       
    }

    @FXML
    private void EditCashier(ActionEvent event) throws ClassNotFoundException, SQLException 
    {
        model.Employemanagmantmodel mo = new model.Employemanagmantmodel();
        
        String id = edittxtId.getText().trim();
        String name = edittxtName.getText().trim();
        String email = edittxtEmail.getText().trim();
        String pass = edittxtPassword.getText();
        
        if(id.isEmpty() || name.isEmpty() || email.isEmpty() || pass.isEmpty()) 
        {
        Alert al = new Alert(Alert.AlertType.ERROR);
        al.setTitle("Invalid Input");
        al.setHeaderText("Empty Fields Detected");
        al.setContentText("Must have Employee ID, Name, Email");
        al.showAndWait();
        return;
       }
        mo.setEmpId(id);
        mo.setEmpName(name);
        mo.setEmpMailId(email);
        mo.setEmpPassword(pass);
        try {
        Employemanagmentdao.updateinsertemploye(mo);
        } catch (SQLException ex) {
            Alert al = new Alert(Alert.AlertType.WARNING);
            al.setTitle("Database Error");
            al.setContentText("Give different Id or Text Name or Email");
            al.showAndWait();
            return;
        }
        int result = Employemanagmentdao.updateinsertemploye(mo); 

        if(result > 0) {
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setTitle("Success");
            al.setHeaderText("Updated Successfully");
            al.setContentText("Employee record Updated.");
            al.showAndWait();
        } else {
            Alert al = new Alert(Alert.AlertType.WARNING);
            al.setTitle("Not Found");
            al.setHeaderText("No Employee Found");
            al.setContentText("Invalid Employee ID!");
            al.showAndWait();
        }
        edittxtId.clear();
        edittxtName.clear();
        edittxtEmail.clear();
        edittxtPassword.clear();
    }

    @FXML
    private void showAllCashiers(ActionEvent event) throws SQLException, ClassNotFoundException
    {
        List<model.Employemanagmantmodel> list = Employemanagmentdao.showall();
        ObservableList<model.Employemanagmantmodel> obList = FXCollections.observableArrayList(list);
        tableCashiers.setItems(obList);
    }


    @FXML
    private void tableClicked(MouseEvent event) {
    }
    
}
