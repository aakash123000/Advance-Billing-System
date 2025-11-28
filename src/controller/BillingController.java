package controller;

import billingsystem.dao.Billdao;
import static dao.Productdao.truncate;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javax.imageio.ImageIO;
import model.Billmodel;
import model.Billslipmodel;
import model.Customermodel;
import model.Productmodel;
import model.paymentmodel;
import util.Scanbarcode;
import static util.Scanbarcode.initScanner;
import static util.Scanqrcode.scanqrcode;


public class BillingController implements Initializable {
    @FXML
    private ImageView logoImage;
    @FXML
    private TextField txtmail;
    @FXML
    private Button btnSendMail;
    @FXML
    private Button btnPrint;
    @FXML
    private TableView<Billslipmodel> billtable;
    @FXML
    private TableColumn<Billslipmodel, String> tableid;
    @FXML
    private TableColumn<Billslipmodel, String> tblproduct;
    @FXML
    private TableColumn<Billslipmodel, String> tableqty;
    @FXML
    private TableColumn<Billslipmodel, Double> tblrate;
    @FXML
    private TableColumn<Billslipmodel, Double> tblgst;
    @FXML
    private TableColumn<Billslipmodel, Double> tbltotal;
    @FXML
    private Label billno;
    @FXML
    private Label date;
    @FXML
    private Label time;
    @FXML
    private Label cusname;
    @FXML
    private Label cusid;
    @FXML
    private Label cusphone;
    @FXML
    private Label cusdiscount;
    @FXML
    private Label subtotal;
    @FXML
    private Label discount;
    @FXML
    private Label granttotal;
    @FXML
    private Button btnScanCustomer;
    @FXML
    private Button btnScanProduct;
    @FXML
    private ComboBox<String> cmbRole;
    @FXML
    private ComboBox<String> payment;
    
    private ObservableList<Billslipmodel> billItems = FXCollections.observableArrayList();
    @FXML
    private AnchorPane billPane;
    @FXML
    private Button btnScanqr;

    @Override
    public void initialize(URL url, ResourceBundle rb) 
    {
        cmbRole.getItems().addAll("ADMIN", "EMPLOYEE");
        payment.getItems().addAll("CASH","ONLINE");
        //current date 
        LocalDate now = LocalDate.now();
        String currentdate = now.toString();
        date.setText(currentdate);
        //current time 
        String timeStr = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a"));
        time.setText(timeStr);
        //generate billid
        int randomNum = (int)(Math.random() * 9000) + 1000;
        String billid = Integer.toString(randomNum);
        billno.setText("BILL"+billid);
        
        tableid.setCellValueFactory(new PropertyValueFactory<>("proid"));
        tblproduct.setCellValueFactory(new PropertyValueFactory<>("proname"));
        tableqty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        tblrate.setCellValueFactory(new PropertyValueFactory<>("rate"));
        tblgst.setCellValueFactory(new PropertyValueFactory<>("gst"));
        tbltotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        billtable.setItems(billItems);
        
    }    

    @FXML
    private void onScanCustomer(ActionEvent event) throws ClassNotFoundException, SQLException 
    {
        // Scan QR 
        String res = scanqrcode();
        // Set customer ID label
        cusid.setText(res);

        // Call DAO
        dao.Customerdao obj = new dao.Customerdao();
        Customermodel mo = obj.scancus(res);

        if (mo != null) {
            // Set values to labels
            cusname.setText(mo.getName());
            cusphone.setText(mo.getPhonenumber());
            cusdiscount.setText(String.valueOf(mo.getDiscount()));
            discount.setText(String.valueOf(mo.getDiscount()));
            // Set email in textfield
            txtmail.setText(mo.getEmail());
        } 
        else {
            cusname.setText("Not Found");
            cusphone.setText("-");
            cusdiscount.setText("-");
            txtmail.setText("");
        }
    }
    @FXML
    private void onScanProduct(ActionEvent event) {
    Scanbarcode.initScanner((String proid) -> {
        try {
            dao.Productdao pro = new dao.Productdao();
            dao.BillDao bill = new dao.BillDao();
            ArrayList<Productmodel> billshowbyid = pro.billshowbyid(proid);

            for (Productmodel temp : billshowbyid) {
                // Billmodel
                model.Billmodel mo = new model.Billmodel();
                mo.setBilldate(date.getText());
                mo.setBillid(billno.getText());
                mo.setBillrole(cmbRole.getValue());
                mo.setProductid(temp.getProid());
                mo.setProductname(temp.getProname());
                mo.setQty("1");
                mo.setRate(temp.getProprice());
                mo.setCusid(cusid.getText());
                mo.setCusname(cusname.getText());
                mo.setGst(8);

                // Calculate total with GST
                double total = temp.getProprice() + (temp.getProprice() * 8 / 100);
                mo.setTotalamount(total);

                // Safe parsing of discount
                double disc = 0;
                String dis = discount.getText();
                if (dis != null && !dis.isEmpty()) {
                    try {
                        disc = Double.parseDouble(dis);
                    } catch (NumberFormatException e) {
                        disc = 0; // default if invalid
                    }
                }
                mo.setGranttotal(disc);

                // Payment
                mo.setPayment(payment.getValue());

                // Insert into bill
                dao.BillDao.insertbill(mo);

                // BillSlipmodel
                dao.Billslipdao slip = new dao.Billslipdao();
                model.Billslipmodel moslip = new model.Billslipmodel();
                moslip.setProid(temp.getProid());
                moslip.setProname(temp.getProname());
                moslip.setQty("1");
                moslip.setRate(temp.getProprice());
                moslip.setGst(8);
                moslip.setTotal(total);
                slip.slip(moslip);

                // Update TableView and totals
                Platform.runLater(() -> {
                    billItems.add(moslip);

                    // Subtotal = sum of all totals
                    double sum = billItems.stream()
                                          .mapToDouble(Billslipmodel::getTotal)
                                          .sum();
                    subtotal.setText(String.format("%.2f", sum));

                    // Safe discount parsing
                    double discValue = 0;
                    String discText = discount.getText();
                    if (discText != null && !discText.isEmpty()) {
                        try {
                            discValue = Double.parseDouble(discText);
                        } catch (NumberFormatException e) {
                            discValue = 0;
                        }
                    }

                    // Grant total calculation with -5% extra discount
                    double grant = (sum - sum * 0.05) - discValue;
                    granttotal.setText(String.format("%.2f", grant));
                });
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(BillingController.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(BillingController.class.getName()).log(Level.SEVERE, null, ex);
        }
    });
}


    @FXML
    private void onSendMail(ActionEvent event) throws ClassNotFoundException, SQLException, IOException 
    {
        
        //top customer
        model.Cusbillreportmodel mo = new model.Cusbillreportmodel();
        dao.Cusbillreportdao cusdao = new dao.Cusbillreportdao();
        mo.setDate(date.getText());
        mo.setBillno(billno.getText());
        mo.setCusid(cusid.getText());
        mo.setCusname(cusname.getText());
        String st = subtotal.getText();
        double subtotal = Double.parseDouble(st);
        mo.setSubtotal(subtotal);
        String grant = granttotal.getText();
        double gtotal = Double.parseDouble(grant);
        mo.setGranttotal(gtotal);
        cusdao.topcus(mo);
        
        
        truncate();
        Scanbarcode.closeScanner();
        try {
        // Take a snapshot of the inner AnchorPane
        WritableImage image = billPane.snapshot(new SnapshotParameters(), null);

        // Save as PNG
        String billNumber = billno.getText(); // Or billno.getText() if dynamic
        File file = new File("C:\\bills\\"+billNumber+".png");

        ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", file);
    } catch (IOException e) {
        e.printStackTrace();
    }
        
        String billnumber = billno.getText();
        String email = txtmail.getText();
        util.Billmailsender obj = new util.Billmailsender();
        obj.billsender(billnumber, email);
       
    }

    @FXML
    private void onPrint(ActionEvent event) throws ClassNotFoundException, SQLException 
    {
        //top customer 
        model.Cusbillreportmodel mo = new model.Cusbillreportmodel();
        dao.Cusbillreportdao cusdao = new dao.Cusbillreportdao();
        mo.setDate(date.getText());
        mo.setBillno(billno.getText());
        mo.setCusid(cusid.getText());
        mo.setCusname(cusname.getText());
        String st = subtotal.getText();
        double subtotal = Double.parseDouble(st);
        mo.setSubtotal(subtotal);
        String grant = granttotal.getText();
        double gtotal = Double.parseDouble(grant);
        mo.setGranttotal(gtotal);
        cusdao.topcus(mo);
        
        truncate();
        Scanbarcode.closeScanner();
        try {
        // Take a snapshot of the inner AnchorPane
        WritableImage image = billPane.snapshot(new SnapshotParameters(), null);

        // Save as PNG
        String billNumber = billno.getText(); // Or billno.getText() if dynamic
        File file = new File("C:\\bills\\"+billNumber+".png");

        ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", file);
    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    private void onScanqr(ActionEvent event) throws IOException 
    {
        Scanbarcode.closeScanner();
        
        paymentmodel mo = new paymentmodel();
        mo.setOrderid(billno.getText());
        mo.setGrantrate(granttotal.getText());

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/payment.fxml"));
        Parent root = loader.load();

        PaymentController controller = loader.getController();
        controller.setPaymentData(mo);   // <-- PASS DATA HERE

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();
    }

}