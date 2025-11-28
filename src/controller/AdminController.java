package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import util.Generatebarcode;

public class AdminController implements Initializable {

    @FXML
    private Button btnCustomer;
    @FXML
    private Button btnBilling;
    @FXML
    private Button btnDashboard;
    @FXML
    private AnchorPane mainContent;
    @FXML
    private StackPane contentBox;
    @FXML
    private Label lblWelcome;
    @FXML
    private Button btnEmployee;
    @FXML
    private Button btnProduct;
    @FXML
    private Button btnSettings;
    @FXML
    private Button btnReport;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        zoomInEffect();
    }

    private void zoomInEffect() {
        ScaleTransition scale = new ScaleTransition(Duration.seconds(1.2), lblWelcome);
        scale.setFromX(0.2);
        scale.setFromY(0.2);
        scale.setToX(1);
        scale.setToY(1);

        FadeTransition fade = new FadeTransition(Duration.seconds(1.2), lblWelcome);
        fade.setFromValue(0);
        fade.setToValue(1);

        ParallelTransition pt = new ParallelTransition(scale, fade);
        pt.play();
    }

    
    @FXML
    private void employe(ActionEvent event) throws IOException 
    {
            AnchorPane employePane = FXMLLoader.load(getClass().getResource("/view/Employemanagment.fxml"));
            mainContent.getChildren().setAll(employePane);
            AnchorPane.setTopAnchor(employePane, 0.0);
            AnchorPane.setBottomAnchor(employePane, 0.0);
            AnchorPane.setLeftAnchor(employePane, 0.0);
            AnchorPane.setRightAnchor(employePane, 0.0);
    }
    @FXML
    private void product(ActionEvent event) throws IOException
    {
            AnchorPane productpane = FXMLLoader.load(getClass().getResource("/view/Product.fxml"));
            mainContent.getChildren().setAll(productpane);
            AnchorPane.setTopAnchor(productpane, 0.0);
            AnchorPane.setBottomAnchor(productpane, 0.0);
            AnchorPane.setLeftAnchor(productpane, 0.0);
            AnchorPane.setRightAnchor(productpane, 0.0);
    }
    @FXML
    private void customer(ActionEvent event) throws IOException 
    {
            AnchorPane customerPane = FXMLLoader.load(getClass().getResource("/view/Customer.fxml"));
            mainContent.getChildren().setAll(customerPane);
            AnchorPane.setTopAnchor(customerPane, 0.0);
            AnchorPane.setBottomAnchor(customerPane, 0.0);
            AnchorPane.setLeftAnchor(customerPane, 0.0);
            AnchorPane.setRightAnchor(customerPane, 0.0);
    }
    @FXML
    private void billing(ActionEvent event) throws IOException
    {
            AnchorPane billingPane = FXMLLoader.load(getClass().getResource("/view/Billing.fxml"));
            mainContent.getChildren().setAll(billingPane);
            AnchorPane.setTopAnchor(billingPane, 0.0);
            AnchorPane.setBottomAnchor(billingPane, 0.0);
            AnchorPane.setLeftAnchor(billingPane, 0.0);
            AnchorPane.setRightAnchor(billingPane, 0.0);
    }
    @FXML
    private void dashboard(ActionEvent event) throws IOException
    {
    }
    @FXML
    private void settings(ActionEvent event) 
    {
        System.out.println("Settings clicked");
    }

    @FXML
    private void report(ActionEvent event) throws IOException {
            AnchorPane Report= FXMLLoader.load(getClass().getResource("/view/Report.fxml"));
            mainContent.getChildren().setAll(Report);
            AnchorPane.setTopAnchor(Report, 0.0);
            AnchorPane.setBottomAnchor(Report, 0.0);
            AnchorPane.setLeftAnchor(Report, 0.0);
            AnchorPane.setRightAnchor(Report, 0.0);
    }
}
