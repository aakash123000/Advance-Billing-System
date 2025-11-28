/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

/**
 * FXML Controller class
 *
 * @author lenovo
 */
public class EmployeController implements Initializable {
    @FXML
    private Button btnCustomer;
    @FXML
    private Button btnBilling;
    @FXML
    private Button btnDashboard;
    @FXML
    private Button btnReport;
    @FXML
    private AnchorPane mainContent;
    @FXML
    private StackPane contentBox;
    @FXML
    private Label lblWelcome;

    /**
     * Initializes the controller class.
     */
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
    private void customer(ActionEvent event) throws IOException {
            AnchorPane customerPane = FXMLLoader.load(getClass().getResource("/view/Customer.fxml"));
            mainContent.getChildren().setAll(customerPane);
            AnchorPane.setTopAnchor(customerPane, 0.0);
            AnchorPane.setBottomAnchor(customerPane, 0.0);
            AnchorPane.setLeftAnchor(customerPane, 0.0);
            AnchorPane.setRightAnchor(customerPane, 0.0);
    }

    @FXML
    private void billing(ActionEvent event) throws IOException {
            AnchorPane billingPane = FXMLLoader.load(getClass().getResource("/view/billing.fxml"));
            mainContent.getChildren().setAll(billingPane);
            AnchorPane.setTopAnchor(billingPane, 0.0);
            AnchorPane.setBottomAnchor(billingPane, 0.0);
            AnchorPane.setLeftAnchor(billingPane, 0.0);
            AnchorPane.setRightAnchor(billingPane, 0.0);
    }

    @FXML
    private void dashboard(ActionEvent event) {
        
    }

    @FXML
    private void report(ActionEvent event) {
    }
    
}
