package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class loginController implements Initializable {
    @FXML
    private TextField txtUserid;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private ComboBox<String> cmbRole;
    @FXML
    private Button btnLogin;
    @FXML
    private Button btnRegister;

    
    @Override
    public void initialize(URL url, ResourceBundle rb) 
    { 
        cmbRole.getItems().addAll("ADMIN", "EMPLOYEE");
    }    

    @FXML
    private void handleLogin(ActionEvent event) throws IOException {
        
        String id= txtUserid.getText();
        String pass = txtPassword.getText();
        String combo = cmbRole.getValue();
        
        
        if(id.equals("emp_123") && pass.equals("aakash") && combo.equals("EMPLOYEE"))
        {
            Stage stage = new Stage();
            Parent root = FXMLLoader.load(getClass().getResource("/view/Employe.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Billing System");
            stage.setScene(scene);
            stage.setResizable(true);
            stage.show();
        }
        else if(id.equals("admin_123") && pass.equals("aakash") && combo.equals("ADMIN"))
        {
            Stage stage = new Stage();
            Parent root = FXMLLoader.load(getClass().getResource("/view/Admin.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Billing System");
            stage.setScene(scene);
            stage.setResizable(true);
            stage.show();
        }
        else
        {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Invalid username or password");
            al.setHeaderText("plss rigester and login...");
            al.showAndWait();
        }
    }

    @FXML
    private void handleRegister(ActionEvent event) throws IOException 
    {
        Stage stage = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource("/view/Rigester.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Billing System");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.show();
    }
}