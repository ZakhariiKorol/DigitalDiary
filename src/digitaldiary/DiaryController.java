package digitaldiary;

import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import java.util.List;

/**
 * Controls the user interface and interactions for the digital diary.
*/
public class DiaryController {
    private final TextArea diaryTextArea; // Text area for writing diary entries
    private final VBox layout; // Main layout container
    private final ListView <String> entriesList; // ListView to display saved entries
    private final Button saveButton, viewButton, deleteButton; // Buttons for actions
    
    // Tracks if entries list is visible
    private boolean isListVisible = false;
    
    // Style buttons
    private final String defaultGreenButton = "";
    private final String enteredGreenButton = "";
    private final String pressedGreenButton = "";
    
    private final String defaultBlueButton = "";
    private final String enteredBlueButton = "";
    private final String pressedBlueButton = "";
    
    private final String defaultRedButton = "";
    private final String enteredRedButton = "";
    private final String pressedRedButton = "";
    
    // Constructor initializes UI components and sets up event handlers.
    public DiaryController() {
        diaryTextArea = new TextArea();
        diaryTextArea.setPromptText("Write your diary entry here");
        
        entriesList = new ListView<>();
        entriesList.setStyle("-fx-border-color: gray; -fx-border-radius: 5; -fx-padding: 5;");
        entriesList.setVisible(false); //Hide list of entries initially
        
        // Initialize buttons with text
        saveButton = new Button("Save Entry");
        viewButton = new Button("View Entry");
        deleteButton = new Button("Delete Entry");
        
        // Style buttons
        saveButton.setStyle(
                "-fx-background-color: #2ECC71;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;");
        viewButton.setStyle(
                "-fx-background-color: #3498DB;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );
        deleteButton.setStyle(
                "-fx-background-color: #E74C3C;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );
        
        // Set button actions
        saveButton.setOnAction(e -> saveEntry());
        viewButton.setOnAction(e -> toggleEntriesVisibility());
        deleteButton.setOnAction(e -> deleteEntry());
        
        // Visual for buttons
        saveButton.setOnMouseEntered(e -> 
        saveButton.setStyle(
                "-fx-background-color: #3DDB84;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 2);"));
        saveButton.setOnMouseExited(e ->
        saveButton.setStyle(
                "-fx-background-color: #2ECC71;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        ));
        
        saveButton.setOnMousePressed(e ->
        saveButton.setStyle(
                "-fx-background-color: #27AE60;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand"
        ));
        
        saveButton.setOnMouseReleased(e ->
        saveButton.setStyle(
                "-fx-background-color: #3DDB84;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 2);"
        ));
        
        viewButton.setOnMouseEntered(e -> 
        viewButton.setStyle(
                "-fx-background-color: #5DADE2;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 2);"));
        viewButton.setOnMouseExited(e ->
        viewButton.setStyle(
                "-fx-background-color: #3498DB;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"));
        
        viewButton.setOnMousePressed(e ->
        viewButton.setStyle(
                "-fx-background-color: #2E86C1;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        ));
        
        viewButton.setOnMouseReleased(e ->
        viewButton.setStyle(
                "-fx-background-color: #5DADE2;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 2);"
        ));
        
        deleteButton.setOnMouseEntered(e -> 
        deleteButton.setStyle(
                "-fx-background-color: #EC7063;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 2);"
        ));
        deleteButton.setOnMouseExited(e ->
        deleteButton.setStyle(
                "-fx-background-color: #E74C3C;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        ));
        
        deleteButton.setOnMousePressed(e ->
        deleteButton.setStyle(
                "-fx-background-color: #CB4335;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        ));
        
        deleteButton.setOnMouseReleased(e ->
        deleteButton.setStyle(
                "-fx-background-color: #EC7063;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 2);"
        ));
        
        // Arrange UI elements inside a vertical layout
        layout = new VBox(10, diaryTextArea, saveButton, viewButton, deleteButton, entriesList);
        
        // Set spacing and padding
        layout.setSpacing(15);
        layout.setPadding(new Insets(20));
        
        // Set style for layout
        layout.setStyle("-fx-background-color: lightgray;");
        
        // Load existing diary entries into the list
        viewEntries();
    }
    
    // Returns the layout for display in the scene for the Main class
    public VBox getView() { 
        return layout; 
    }
    
    // Saves a diary entry to the file and updates the list if visible.
    private void saveEntry() {
        String entry = diaryTextArea.getText();
        if (!entry.isEmpty()) {
            FileHandler.saveEntry(entry); // Calls the saveEntry method from the FileHandler class
            diaryTextArea.clear(); // Clear the input field
            if (isListVisible) {
                viewEntries(); // Refresh the list if visible
            }
        }
    }
    
    // Loads entries from the file and displays them in the ListView.
    private void viewEntries() {
        List<String> entries = FileHandler.loadEntries(); // Calls loadEntries method from the FileHandler class
        entriesList.getItems().setAll(entries);
    }
    
    // Toggles the visibility of the entries list if "View Entry" Button is pressed
    private void toggleEntriesVisibility() {
        isListVisible = !isListVisible;
        entriesList.setVisible(isListVisible);
        
        if (isListVisible) {
            viewEntries();
        }
    }
    
    // Deletes the selected diary entry from the file.
    private void deleteEntry() {
        String selectedEntry = entriesList.getSelectionModel().getSelectedItem();
        if (selectedEntry != null) {
            FileHandler.deleteEntry(selectedEntry); // Calls deleteEntry method from the FileHandler class
            viewEntries(); // Refresh the list after deletion
        }
    }
}