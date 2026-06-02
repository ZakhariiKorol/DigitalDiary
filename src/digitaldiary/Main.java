package digitaldiary;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author Zakharii
 */

/**
 * The main entry point of the application.
 * This class initializes and starts the JavaFX GUI.
 */
public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        // Create the DiaryController which handles the UI and logic
        DiaryController diaryController = new DiaryController();
        
        // Ensure getView() is not null before proceeding
         if (diaryController.getView() == null) {
            System.err.println("Error: getView() returned null. Check DiaryController.");
            return;
        }
        // Create the scene
        Scene scene = new Scene(diaryController.getView(), 500, 500);
        
        // Set Stage and Scene
        primaryStage.setResizable(false);
        primaryStage.setTitle("Digital Diary");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }   
}