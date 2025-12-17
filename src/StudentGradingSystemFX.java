import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



public class StudentGradingSystemFX extends Application {

    @Override
    public void start(Stage stage){
         //taking inputs
        TextField nameField=new TextField();
        nameField.setPromptText("Student Name");

        TextField classField=new TextField();
        classField.setPromptText("Class"); //setPromptText is as same placeholder placeholders

        TextField mathField = new TextField();
        mathField.setPromptText("Math Marks");

        TextField phyField = new TextField();
        phyField.setPromptText("Physics Marks");

        TextField chemField = new TextField();
        chemField.setPromptText("Chemistry Marks");

        TextField engField = new TextField();
        engField.setPromptText("English Marks");

        TextField urduField = new TextField();
        urduField.setPromptText("Urdu Marks");

        Button btn = new Button("Add Student");

        // ListView displays multiple items (student names) in a scrollable list on the screen.
        ListView<String> studentList=new ListView<>();

        //Vertical box top to bottom align everything (10) means space of 10px and show everything on screen in this order
        // describe the order
        VBox root=new VBox(10,
                nameField, classField,
                mathField, phyField, chemField,
                engField, urduField,
                btn, studentList);
        root.setPadding(new javafx.geometry.Insets(10));

          btn.setOnAction(e ->{

            try {
                // Get input values
                String name = nameField.getText();
                int standard = Integer.parseInt(classField.getText());
                double math = Double.parseDouble(mathField.getText());
                double phy = Double.parseDouble(phyField.getText());
                double chem = Double.parseDouble(chemField.getText());
                double eng = Double.parseDouble(engField.getText());
                double urdu = Double.parseDouble(urduField.getText());

                // Call backend method
                StudentGrading.addStudentFromFX(name, standard, math, phy, chem, eng, urdu);

                // Update list
                studentList.getItems().setAll(StudentGrading.getStudentNames());

                // Clear fields
                nameField.clear();
                classField.clear();
                mathField.clear();
                phyField.clear();
                chemField.clear();
                engField.clear();
                urduField.clear();

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid Input!");
                alert.show();
            }

                });

        // Scene
        Scene scene = new Scene(root, 400, 500);
        stage.setScene(scene);
        stage.setTitle("Student Grading System FX");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

