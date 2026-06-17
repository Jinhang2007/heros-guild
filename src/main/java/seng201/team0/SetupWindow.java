package seng201.team0;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import seng201.team0.gui.SetupController;

import java.io.IOException;


/**
 * JavaFX window class used to launch the setup window.
 * 用于启动 SetupWindow 的 JavaFX 窗口类。
 */
public class SetupWindow extends Application{
    /**
     * Starts the JavaFX window.
     * 启动 JavaFX 窗口。
     *
     * @param primaryStage the primary stage value used by this method
     *        本方法使用的 primaryStage 参数
     */
    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader baseLoader = new FXMLLoader(getClass().getResource("/fxml/setup.fxml"));
        Parent root = baseLoader.load();

        SetupController setupController = baseLoader.getController();
        setupController.init(primaryStage);

        primaryStage.setTitle("Hero Guild Against The Demon King");
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    /**
     * Launches the JavaFX application from a safe wrapper method.
     * 通过安全的包装方法启动 JavaFX 应用程序。
     *
     * @param args the args value used by this method
     *        本方法使用的 args 参数
     */
    public static void launchWrapper(String [] args) {
        launch(args);
    }

}

