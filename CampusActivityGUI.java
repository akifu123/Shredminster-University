import javafx.application.Application;
import javafx.stage.Stage;

import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

// animation stuff
import javafx.animation.ScaleTransition;
import javafx.animation.FadeTransition;
import javafx.animation.Animation;
import javafx.util.Duration;

// to create artificial space between elements inside a box
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

// for the glowing green online ball
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.effect.DropShadow;

import java.util.ArrayList;



/**
 * This will create a GUI window using JavaFX
 *
 * @author Ahnaf Akif, Inno Paolo Burgos de Leoz
 * @version 1.1
 */


// this class extends Application which is required for any JavaFX app to work
public class CampusActivityGUI extends Application {
    private CampusActivityPlanner planner;
    
    // stage is basically the window javafx creates 
    // gets called automatically when the app starts
    @Override
    public void start(Stage stage) {


        CampusActivityPlanner planner = new CampusActivityPlanner();

        // Step 2: Create your sample data source
        SampleActivities sampleDataSource = new SampleActivities();

        // Step 3: Extract the list and load it into the planner
        planner.loadActivities(sampleDataSource.getActivities());

        // 3. Now load into ListView


        ListView<CampusActivity> activityList = new ListView<>();

// 2. Fetch data from the planner and feed it to the UI list
        activityList.getItems().addAll(planner.getAllActivities());
        // MAIN WINDOW 
        // will have left, center, right panels
        HBox paneWrapper = new HBox();
        
        // the 10 is the gap between elements in pixels
        VBox root = new VBox(10);
        
        // this is to center all elements inside root
        root.setPrefWidth(900);
        root.setFillWidth(false);
    
        Pane leftSide = new Pane();
        Pane rightSide = new Pane();
        HBox.setHgrow(leftSide, Priority.ALWAYS);
        HBox.setHgrow(rightSide, Priority.ALWAYS);
        leftSide.setMinWidth(0);
        rightSide.setMinWidth(0);
        
        paneWrapper.getChildren().addAll(leftSide, root, rightSide);
        
        
        // IMAGE 
        // resize + center
        Image campusImage = new Image("file:campus.jpg");
        ImageView imageView = new ImageView(campusImage);
    
        // banner style size
        imageView.setFitHeight(350);
        imageView.setFitWidth(750);
        //imageView.setPreserveRatio(true);
        
        // center wrapper
        HBox imageBox = new HBox(imageView);
        imageBox.setAlignment(javafx.geometry.Pos.CENTER);

        
        // TITLE
        Label title = new Label("Shredminster University's Campus Activity Planner");
        
        // this animates the title because Roger Waters willed so
        ScaleTransition pulse = new ScaleTransition(Duration.seconds(1.5), title);
        pulse.setFromX(1);
        pulse.setToX(1.03);
        pulse.setFromY(1);
        pulse.setToY(1.03);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.play();
        
        
        // SORTING BUTTONS
        // three buttons to demonstrate our different sorting/filtering methods
        Button sortByDateButton = new Button("Sort by Date");
        Button sortByNameButton = new Button("Sort by Name");
        Button availableOnlyButton = new Button("Show Available Only");
        // putting them side by side with HBox
        HBox sortBox = new HBox(10, sortByDateButton, sortByNameButton, availableOnlyButton);
        sortBox.setStyle("-fx-padding: 0 0 10 0;");

        
        // ACTIVITY LIST
        // ListView shows our CampusActivity objects in a scrollable list
        // it calls toString() on each activity to decide what text to show
        // which is why we overrode toString() in CampusActivity
        ListView<CampusActivity> activityList = new ListView<>();
        activityList.getItems().addAll(planner.getAllActivities());
        // limit the height so it doesnt take up the whole window
        activityList.setPrefHeight(150);
        activityList.setPrefWidth(800);
        
        
        // SELECTED ACTIVITY DETAILS
        // this label updates when the user clicks on an activity in the list
        // it shows getActivityInfo() which is different for each subclass
        Label detailsLabel = new Label("Click an activity to see details");
        

        // listenerfor every time the selected item in the list changes
        // activityList.getSelectionModel() returns an object that controls selection
        // .selectedItemProperty() returns a property (observable value) because why not
        activityList.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> {
                // newValue is the newly selected CampusActivity object
                
                // only update UI if a valid selection exists
                if (newValue != null) {
                    detailsLabel.setText(newValue.getActivityInfo());
                    detailsLabel.setStyle("-fx-font-style: normal;");
                }
            }
        );
        
        
        // FESTIVAL STYLE LINEUP SECTION
        VBox lineupSection = new VBox(5, sortBox, activityList, detailsLabel);
        lineupSection.setMaxWidth(Double.MAX_VALUE);
        lineupSection.setFillWidth(true);
        lineupSection.setAlignment(javafx.geometry.Pos.CENTER);
        HBox lineupWrapper = new HBox(lineupSection);
        lineupWrapper.setAlignment(javafx.geometry.Pos.CENTER);

        
        // PARTICIPANT
        // radio buttons so user can pick if student or organizer
        // ToggleGroup makes sure only one can be selected at a time
        Label typeLabel = new Label("I am a:");
        ToggleGroup typeGroup = new ToggleGroup();

        RadioButton studentButton = new RadioButton("Student");
        studentButton.setToggleGroup(typeGroup);
        // student is the default selection when the app opens
        studentButton.setSelected(true);

        RadioButton organizerButton = new RadioButton("Organizer");
        organizerButton.setToggleGroup(typeGroup);

        // HBox puts the radio buttons side by side instead of stacked
        HBox typeBox = new HBox(15, typeLabel, studentButton, organizerButton);

        
        // INPUT FIELDS 
        // text field for the participant id
        TextField idField = new TextField();
        
        // gray hint text that shows when the field is empty
        idField.setPromptText("Enter your student ID (e.g. s666666)");

        // text field for the participants name
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name, fellow shredder");

        
        // REGISTER BUTTONS 
        // HBox to put both buttons next to each other
        Button registerButton = new Button("Register");
        Button registerWithNoteButton = new Button("Register with Note");
        HBox buttonBox = new HBox(10, registerButton, registerWithNoteButton);

        // wrap the input fields in a V(andal)Box so i can center align them suckers 
        VBox inputBox = new VBox(10, typeBox, idField, nameField, buttonBox);
        inputBox.setAlignment(javafx.geometry.Pos.CENTER);
        inputBox.setPrefWidth(225);
        
        
        // RESULT LABEL 
        // this starts empty and gets updated after the user clicks register
        Label resultLabel = new Label();
        
        
        // SHOW REGISTRATION and CLEAR BUTTON + TOTAL COUNT
        Button showRegistrationsButton = new Button("Show Registrations");
        Button clearRegistrationsButton = new Button("Clear");
        Label totalLabel = new Label("Total registrations: 0");
        
        // throw dem in da box including a spacer to push the total count label to the very bottom
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        VBox registrationsListLabel = new VBox(10, showRegistrationsButton, clearRegistrationsButton, spacer, totalLabel);
        
        
        // REGISTRATIONS LIST
        // shows who is registered for the selected activity
        ListView<String> registrationsList = new ListView<>();
        registrationsList.setPrefHeight(180);
        registrationsList.setPrefWidth(500);

        
        // throw the bottom elements in da box
        HBox bottoms = new HBox(10, registrationsList, registrationsListLabel);
        
        
        // SORTING BUTTON LOGIC 
        // sort by date - this is the natural order from our Comparable implementation
        // getAllActivities() returns the TreeSet as a list which is already date sorted
        sortByDateButton.setOnAction(e -> {
            activityList.getItems().clear();
            activityList.getItems().addAll(planner.getAllActivities());
        });

        // sort by name uses our Comparator in getActivitiesSortedByName()
        // different from comparable - comparable is inside the class, comparator is outside
        sortByNameButton.setOnAction(e -> {
            activityList.getItems().clear();
            activityList.getItems().addAll(planner.getActivitiesSortedByName());
        });

        // filter uses our stream in getAvailableActivities()
        // only shows activities that still have spots left
        availableOnlyButton.setOnAction(e -> {
            activityList.getItems().clear();
            activityList.getItems().addAll(planner.getAvailableActivities());
        });

        
        // REGISTER BUTTON LOGIC 
        // e is the click event but we dont actually need to use it here
        registerButton.setOnAction(e -> {

            // get whichever activity the user clicked on in the list
            CampusActivity selected = activityList.getSelectionModel().getSelectedItem();

            // if nothing is selected getSelectedItem() returns null so we check for that
            if (selected == null) {
                resultLabel.setText("Please select an activity from the list first ya dunce!");
                return; // stop here, dont try to register
            }

            // get whatever the user typed in the two text fields
            String id = idField.getText();
            String name = nameField.getText();

            // make sure they actually typed something in both fields
            if (id.isEmpty() || name.isEmpty()) {
                resultLabel.setText("Fill in both your ID and your name or the Mothman will come take you!");
                return;
            }

            // figure out which type of participant to create based on radio button
            // isSelected() returns true if that radio button is currently chosen
            Participant participant;
            if (studentButton.isSelected()) {
                participant = new StudentParticipant(id, name);
            } else {
                participant = new OrganizerParticipant(id, name);
            }

            // send everything to the planner and get back a result message
            // the planner handles all the logic, checking duplicates, free spots, etc
            String result = planner.register(participant, selected);
            resultLabel.setText(result);

            // refresh the activity list so the updated spot count shows immediately
            activityList.getItems().clear();
            activityList.getItems().addAll(planner.getAllActivities());
            
            totalLabel.setText("Total registrations: " + planner.getTotalRegistrationCount());
        });

        
        // REGISTER WITH NOTE BUTTON LOGIC 
        // same as above but calls the overloaded register() that takes a useless comment (for now!)
        // note is hardcoded but ideally wed have another text field for it someday
        registerWithNoteButton.setOnAction(e -> {

            CampusActivity selected = activityList.getSelectionModel().getSelectedItem();

            if (selected == null) {
                resultLabel.setText("Please select an activity from the list first!");
                return;
            }

            String id = idField.getText();
            String name = nameField.getText();

            if (id.isEmpty() || name.isEmpty()) {
                resultLabel.setText("Please fill in both your ID and your name!");
                return;
            }

            Participant participant;
            if (studentButton.isSelected()) {
                participant = new StudentParticipant(id, name);
            } else {
                participant = new OrganizerParticipant(id, name);
            }

        
            String note = "registered via note button";
            String result = planner.register(participant, selected, note);
            resultLabel.setText(result);

            // refresh the list again so spot counts update
            activityList.getItems().clear();
            activityList.getItems().addAll(planner.getAllActivities());
            
            totalLabel.setText("Total registrations: " + planner.getTotalRegistrationCount());
        });

        
        // SHOW REGISTRATIONS BUTTON LOGIC
        // calls getRegistrationsForActivity() which loops through the registrations list
        // and finds all registrations that match the selected activitys id
        showRegistrationsButton.setOnAction(e -> {

            CampusActivity selected = activityList.getSelectionModel().getSelectedItem();

            if (selected == null) {
                resultLabel.setText("Confucius says one must select an activity for one to see the registrants...");
                return;
            }

            // get all registrations for this specific activity from the planner
            ArrayList<Registration> regs = planner.getRegistrationsForActivity(selected.getID());

            // clear the registrations list then repopulate it
            registrationsList.getItems().clear();

            if (regs.isEmpty()) {
                // no one has registered yet
                registrationsList.getItems().add("Looks like there's no one here yet. Wanna be the first one?");
            } else {
                // call getRegistrationDetails() on each one
                for (Registration r : regs) {
                    registrationsList.getItems().add(r.getRegistrationDetails());
                }
            }
        });

        
        // CLEAR BUTTON LOGIC
        // just clears the registrations display list, doesnt delete any actual data
        clearRegistrationsButton.setOnAction(e -> {
            registrationsList.getItems().clear();
        });
        
        
        // FAKE STATUS BAR
        Circle statusDot = new Circle(6);
        statusDot.getStyleClass().add("status-dot");
        Label statusLabel = new Label("SYSTEM ONLINE");
        HBox statusBar = new HBox(8, statusDot, statusLabel);
        statusBar.setAlignment(javafx.geometry.Pos.CENTER);
        
        
        // ADDING EVERYTHING TO THE WINDOW, TO THE WALL....
        // order here is the order things appear on screen top to bottom
        root.getChildren().addAll(
            imageBox,
            title,
            lineupWrapper,
            typeBox,
            inputBox,
            buttonBox,
            resultLabel,
            bottoms,
            statusBar
        );
        root.setAlignment(javafx.geometry.Pos.TOP_CENTER);
        
        
        // create the scene with our layout, 900 wide and 700 tall
        //Scene scene = new Scene(root, 900, 750);
        Scene scene = new Scene(paneWrapper, 1300, 750);
        
        // import stylesheet
        scene.getStylesheets().add("file:festival.css");
        paneWrapper.getStyleClass().add("pane-wrapper");
        leftSide.getStyleClass().add("side-left");
        rightSide.getStyleClass().add("side-right");
        imageView.getStyleClass().add("image-view");
        title.getStyleClass().add("title-label");
        detailsLabel.getStyleClass().add("details-label");
        resultLabel.getStyleClass().add("result-label");
        lineupSection.getStyleClass().add("lineup-section");

        stage.getIcons().add(
            new Image("file:tongue-icon.png")
        );
        stage.setTitle("Shredminster University's Campus Activity Planner");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    // javafx requires this main method to start the app
    // launch() is inherited from Application and it calls start() for us
    public static void main(String[] args) {
        launch(args);
    }
}