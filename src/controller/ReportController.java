/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import static java.util.Collections.list;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Cusbillreportmodel;
import model.Reportmodel;

/**
 * FXML Controller class
 *
 * @author lenovo
 */
public class ReportController implements Initializable {
    @FXML
    private DatePicker startDatePicker;
    @FXML
    private DatePicker endDatePicker;
    @FXML
    private Button btnGenerate;
    @FXML
    private TableColumn<?, ?> colCustomerBills;
    @FXML
    private TableColumn<?, ?> colCustomerName;
    @FXML
    private TableColumn<?, ?> colCustomerSpent;
    @FXML
    private TableView<?> customersTable;
    @FXML
    private TableView<Reportmodel> billsTable;
    @FXML
    private TableColumn<Reportmodel, String> colDate;
    @FXML
    private TableColumn<Reportmodel, String> colBillId;
    @FXML
    private TableColumn<Reportmodel, String> colRole;
    @FXML
    private TableColumn<Reportmodel, String> colProductId;
    @FXML
    private TableColumn<Reportmodel, String> colProductname;
    @FXML
    private TableColumn<Reportmodel, String> colQty;
    @FXML
    private TableColumn<Reportmodel, Double> colRate;
    @FXML
    private TableColumn<Reportmodel, String> colCustomerid;
    @FXML
    private TableColumn<Reportmodel, String> colCustomername;
    @FXML
    private TableColumn<Reportmodel, Double> colTotalamt;
    @FXML
    private TableColumn<Reportmodel, String> colpayment;
    @FXML
    private TableView<Cusbillreportmodel> Topcustomer;
    @FXML
    private TableColumn<Cusbillreportmodel, String> colbillno;
    @FXML
    private TableColumn<Cusbillreportmodel, String> coldate;
    @FXML
    private TableColumn<Cusbillreportmodel, String> colcusid;
    @FXML
    private TableColumn<Cusbillreportmodel, String> colcusname;
    @FXML
    private TableColumn<Cusbillreportmodel, Double> colsubtotal;
    @FXML
    private TableColumn<Cusbillreportmodel, Double> colgranttotal;
    @FXML
    private Button btntopcustomer;
    
  
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colBillId.setCellValueFactory(new PropertyValueFactory<>("billid"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colProductId.setCellValueFactory(new PropertyValueFactory<>("productid"));
        colProductname.setCellValueFactory(new PropertyValueFactory<>("name"));  
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colRate.setCellValueFactory(new PropertyValueFactory<>("rate"));
        colCustomerid.setCellValueFactory(new PropertyValueFactory<>("cusid"));
        colCustomername.setCellValueFactory(new PropertyValueFactory<>("cusname"));
        colTotalamt.setCellValueFactory(new PropertyValueFactory<>("totalamt"));
        colpayment.setCellValueFactory(new PropertyValueFactory<>("payment"));
        
        colbillno.setCellValueFactory(new PropertyValueFactory<>("billno"));
        coldate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colcusid.setCellValueFactory(new PropertyValueFactory<>("cusid"));
        colcusname.setCellValueFactory(new PropertyValueFactory<>("cusname"));
        colsubtotal.setCellValueFactory(new PropertyValueFactory<>("subtotal"));
        colgranttotal.setCellValueFactory(new PropertyValueFactory<>("granttotal"));
    }    

    @FXML
    private void onGenerateReport(ActionEvent event) throws ClassNotFoundException, SQLException 
    {
        LocalDate sdate = startDatePicker.getValue();
        String startdate = sdate.toString();
  
        LocalDate edate = endDatePicker.getValue();
        String enddate = edate.toString();
        
        model.Reportmodel mo = new model.Reportmodel();
        mo.setStartdate(startdate);
        mo.setEnddate(enddate);
        
        dao.Reportdao obj = new dao.Reportdao();
        ArrayList<Reportmodel> al = obj.showreport(mo);
        ObservableList<model.Reportmodel> obList = FXCollections.observableArrayList(al);
        billsTable.setItems(obList);
    }

    @FXML
    private void ontopcustomer(ActionEvent event) throws ClassNotFoundException, SQLException {
        LocalDate sdate = startDatePicker.getValue();
        String startdate = sdate.toString();
  
        LocalDate edate = endDatePicker.getValue();
        String enddate = edate.toString();
        
        model.Cusbillreportmodel mo = new model.Cusbillreportmodel();
        mo.setStartdate(startdate);
        mo.setEnddate(enddate);
        
        dao.Cusbillreportdao obj = new dao.Cusbillreportdao();
        ArrayList<Cusbillreportmodel> al = obj.getTopCustomers(mo);
        
        ObservableList<model.Cusbillreportmodel> obList = FXCollections.observableArrayList(al);
        Topcustomer.setItems(obList);
    }
    
}
