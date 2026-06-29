package ec.edu.espoch.interface_calculadora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        scene = new Scene(loadFXML("/fxml/Interface-Calculadora"), 600, 400);

        stage.setTitle("Calculadora");

        stage.setScene(scene);

        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String ruta) throws IOException {
    System.out.println(App.class.getResource(ruta + ".fxml"));
    FXMLLoader loader = new FXMLLoader(App.class.getResource(ruta + ".fxml"));
    return loader.load();
}

    public static void main(String[] args) {
        launch();
    }
}