package payment;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Parent root = FXMLLoader.load(getClass().getResource("payment.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Billing System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args); // works ONLY when Main extends Application
    }
}
