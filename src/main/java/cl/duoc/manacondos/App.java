package cl.duoc.manacondos;

import cl.duoc.manacondos.controller.MainController;
import cl.duoc.manacondos.dao.UnidadRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application
{
    @Override
    public void start(Stage stage) throws Exception
    {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("view/MainView.fxml"));
        Scene scene = new Scene(loader.load());

        MainController controller = loader.getController();
        controller.initData(new UnidadRepository());

        stage.setTitle("ManaCondos - Gestión de gastos comunes");
        stage.setScene(scene);
        stage.show();

    }
}
