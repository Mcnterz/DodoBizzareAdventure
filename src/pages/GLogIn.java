package pages;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.User;
import utilities.Database;

public class GLogIn extends BasePage {
	
	// Components 
	private Label loginLb, emailLb, passwordLb, signUpLb; 
	private TextField emailTf; 
	private Hyperlink signUpLink; 
	private PasswordField passwordPf; 
	private Button loginBtt; 
	
	private GridPane gp;
	private HBox signUpHb; 
	private VBox loginVb; 
	
	private Alert E1,E2; 
	
	public GLogIn(Stage stage, Database database) {
		super(stage, database, null);
		setWindowTitle("Login"); 
	}

	@Override
	public void Initialize() {
		loginLb = new Label ("LOGIN"); 
		emailLb = new Label    ("Email        : "); 
		passwordLb = new Label ("Password     : "); 
		signUpLb = new Label ("Don't have an account?"); 
		signUpLink  = new Hyperlink ("Sign Up!");
		
		emailTf = new TextField ();
		emailTf.setPromptText("Email");
		passwordPf = new PasswordField (); 
		passwordPf.setPromptText("Password");
		
		loginBtt = new Button ("Login"); 
		
		gp = new GridPane (); 
		signUpHb = new HBox (); 
		loginVb = new VBox (15); 
		E1 = new Alert (Alert.AlertType.ERROR); 
		E2 = new Alert (Alert.AlertType.ERROR); 
		
	}

	@Override
	public void AddComp() {
		signUpHb.getChildren().addAll(signUpLb, signUpLink);
		loginVb.getChildren().addAll(loginLb, gp ,signUpHb); 
		
	}

	@Override
	public void setLayout() {
		
		// Add components to the GridPane 
		gp.add(emailLb, 0, 0);
		gp.add(emailTf, 1, 0);
		
		gp.add(passwordLb, 0, 1);
		gp.add(passwordPf, 1, 1);
		
		gp.add(loginBtt, 1, 2);
		
		// Styling the Login label
	    loginLb.setFont(Font.font("Arial", FontWeight.BOLD, 24));

	    // Center the VBox that contains everything
	    loginVb.setAlignment(Pos.CENTER);
	    loginVb.setPadding(new Insets(30));
	    
	    // Center align HBox containing Sign Up
	    signUpHb.setAlignment(Pos.CENTER);
	    signUpHb.setSpacing(5);

	    // GridPane spacing and alignment
	    gp.setAlignment(Pos.CENTER);
	    gp.setVgap(10);
	    gp.setHgap(10);
	    
	    // Center the button inside its cell
	    GridPane.setHalignment(loginBtt, HPos.RIGHT);

	    // Center VBox in BorderPane
	    getBp().setCenter(loginVb); 
	}

	@Override
	public void setAction() {
		signUpLink.setOnAction(e->{
			GRegister registerPage = new GRegister (getStage(), getDatabase()); 
			getStage().setScene(registerPage.getScene());
		});
		
		E1.setTitle("Login Error");
		E1.setHeaderText("Error");
		E1.setContentText("Please fill in both email and password field to continue");
		
		E2.setTitle("Login Failed");
		E2.setHeaderText("Error");
		E2.setContentText("The email or password you entered is incorrect. Please try again.");
		
		loginBtt.setOnAction(e->{
			Database db = new Database();
		    String email = emailTf.getText().trim();
		    String password = passwordPf.getText().trim();
			
			// Validation 
		    if (email.isEmpty() || password.isEmpty()) {
			   E1.showAndWait(); 
			   return;
			}
		    
		    // Email & Password in Database Check 
			if (db.validateLogin(email, password)) {
			    User currentUser = db.getUserByEmail(emailTf.getText());
			    System.out.println("Login successful!");
			    
	            User.setCurrentUser(currentUser);
			    
			    try {
			        Stage stage = (Stage) emailTf.getScene().getWindow(); 

			        if (currentUser.getuRole().equals("User")) {
			            // Load User Home Page
			            UHomePage userHome = new UHomePage (stage, db, currentUser);  
			            stage.setScene(userHome.getScene()); 
			        } else if (currentUser.getuRole().equals("Admin")) {
			            // Load Admin Home Page
			            AHomePage adminHome = new AHomePage(stage, db, currentUser); 
			            stage.setScene(adminHome.getScene());
			        }

			    } catch (Exception e1) {
			        e1.printStackTrace();
			    }

			} else {
			    E2.showAndWait(); // assuming E2 is your error alert
			}
		});
		
	}

}
