package pages;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.User;
import utilities.Database;

public class GRegister extends BasePage {

	private Label registerLb, usernameLb, emailLb, passwordLb, genderLb, countryLb, TnCLb, signInLb; 
	private Hyperlink signInHl; 
	private TextField usernameTf, emailTf; 
	private PasswordField passwordPf; 
	private RadioButton mRb, fRb; 
	private ComboBox <String>countryCx; 
	private CheckBox TnCCb; 
	private Button registerBtt; 
	
	private GridPane gp; 
	private ToggleGroup genderTg; 
	private FlowPane genderFp; 
	private HBox signInHb; 
	private VBox registerVb; 
	
	private Alert E1, E2, I; 
	
	public GRegister (Stage stage, Database database) {
		super(stage, database, null);
		setWindowTitle("Register");
	}

	@Override
	public void Initialize() {
		registerLb = new Label ("REGISTER"); 
		usernameLb = new Label ("Username        : "); 
		emailLb = new Label    ("Email             : "); 
		passwordLb = new Label ("Password        : "); 
		genderLb = new Label   ("Gender          : "); 
		countryLb = new Label  ("Country         : "); 
		TnCLb = new Label ("Agree to terms and condition");
		signInLb = new Label ("Already has an account?");
		
		signInHl = new Hyperlink ("Sign In!"); 
		usernameTf = new TextField (); 
		usernameTf.setPromptText("Username");
		emailTf = new TextField (); 
		emailTf.setPromptText("Email");
		passwordPf = new PasswordField (); 
		passwordPf.setPromptText("Password");
		
		mRb = new RadioButton ("Male"); 
		fRb = new RadioButton ("Female"); 
		genderTg = new ToggleGroup (); 
		genderFp = new FlowPane (); 
		countryCx = new ComboBox <> (); 
		TnCCb = new CheckBox (); 
		registerBtt = new Button ("Register"); 
	
		gp = new GridPane ();
		signInHb = new HBox (); 
		registerVb = new VBox (15);
		
		E1 = new Alert (Alert.AlertType.ERROR); 
		E2 = new Alert (Alert.AlertType.ERROR); 
		I = new Alert (Alert.AlertType.INFORMATION); 
	}

	@Override
	public void AddComp() {
		countryCx.getItems().addAll("Indonesia", "Malaysia", "Singapore","Thailand","Vietnam"); 
		countryCx.getSelectionModel().selectFirst();
		
		mRb.setToggleGroup(genderTg);
		fRb.setToggleGroup(genderTg);
		genderFp.getChildren().addAll(mRb,fRb); 
	
		signInHb.getChildren().addAll(signInLb, signInHl); 
		registerVb.getChildren().addAll(registerLb,gp,signInHb); 
	}

	@Override
	public void setLayout() {
		// Add components to the GridPane 
		gp.add(usernameLb, 0, 0);
		gp.add(usernameTf, 1, 0);
		
		gp.add(emailLb, 0, 1);
		gp.add(emailTf, 1, 1);
		
		gp.add(passwordLb, 0, 2);
		gp.add(passwordPf, 1, 2);
		
		gp.add(genderLb, 0, 3);
		gp.add(genderFp, 1, 3);
		
		gp.add(countryLb, 0, 4);
		gp.add(countryCx, 1, 4);
		
		gp.add(TnCCb, 0,5);
		gp.add(TnCLb, 1,5);
		
		gp.add(registerBtt, 1, 6);
		
		// Styling the Register Label 
		registerLb.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		
		// Center the VBox that contains everything
		registerVb.setAlignment(Pos.CENTER);
		registerVb.setPadding(new Insets(30));
		
		// Center align HBox containing Sign In 
		signInHb.setAlignment(Pos.CENTER);
		signInHb.setSpacing(5);

	    // Pane spacing and alignment
		gp.setPadding(new Insets(10, 20, 10, 20));
	    gp.setAlignment(Pos.CENTER);
	    gp.setVgap(10);
	    gp.setHgap(10);
	    genderFp.setHgap(10);
	    
	    // Set Width fields 
	    usernameTf.setMaxWidth(150);
	    emailTf.setMaxWidth(150);
	    passwordPf.setMaxWidth(150);
	    countryCx.setMaxWidth(150);
	    genderFp.setMaxWidth(150);
	    
	    // gridpane items alignment
	    GridPane.setHalignment(usernameLb, HPos.LEFT);
	    GridPane.setHalignment(emailLb, HPos.LEFT);
	    GridPane.setHalignment(passwordLb, HPos.LEFT);
	    GridPane.setHalignment(genderLb, HPos.LEFT);
	    GridPane.setHalignment(countryLb, HPos.LEFT);
	    GridPane.setHalignment(TnCLb, HPos.RIGHT);
	    
	    GridPane.setHalignment(usernameTf, HPos.RIGHT);
	    GridPane.setHalignment(emailTf, HPos.RIGHT);
	    GridPane.setHalignment(passwordPf, HPos.RIGHT);
	    GridPane.setHalignment(genderFp, HPos.RIGHT);
	    GridPane.setHalignment(countryCx, HPos.RIGHT);
	    GridPane.setHalignment(registerBtt, HPos.RIGHT);
	    GridPane.setHalignment(TnCLb, HPos.LEFT);
	    
	    // Center VBox in BorderPane
	    getBp().setCenter(registerVb);
	}

	@Override
	public void setAction() {
		signInHl.setOnAction(e -> {
		    GLogIn loginPage = new GLogIn(getStage(), getDatabase());
		    getStage().setScene(loginPage.getScene());
		});
		
		E1.setTitle("Form Incomplete");
		E1.setHeaderText("Error");
		E1.setContentText("Please fill in all fields before proceeding, including username, email, password, gender, country selection, and agreeing to the terms");
		
		E2.setTitle("Invalid Password");
		E2.setHeaderText("Error");
		E2.setContentText("The password must contain both letters and numbers. Please enter a valid password");
		
		I.setTitle("Registration Successful");
		I.setHeaderText("Message");
		I.setContentText("Your account has been succesfully created!");
		
		registerBtt.setOnAction(e->{
		    String username = usernameTf.getText().trim();
		    String email = emailTf.getText().trim();
		    String password = passwordPf.getText().trim();
		    String gender = mRb.isSelected() ? "Male" : (fRb.isSelected() ? "Female" : "");
		    String country = countryCx.getValue();
		    boolean agreed = TnCCb.isSelected();
			
			// Validation 
			if (username.isEmpty() || email.isEmpty() || password.isEmpty()
		            || gender.isEmpty() || country == null || !agreed) {
			   E1.showAndWait(); 
			   return;
			}
			
			// Password Alphanumeric Check 
			if (!password.matches("^(?=.*[a-zA-Z])(?=.*\\d)[a-zA-Z\\d]+$")) {
			    E2.showAndWait();
			    return;
			}
			
			// Successful registration 
			Database db = new Database();
			String userId = db.generateUserId();
			
			User user = new User();
			user.setuId(userId);
			user.setuUsername(username);
			user.setuEmail(email);
			user.setuPassword(password);
			user.setuGender(gender);
			user.setuCountry(country);
			user.setuRole("User");
			
			boolean isCreated = db.createUser(user);
			
			if (db.createUser(user)) {
			    System.out.println("User created successfully!");
			} else {
			    System.out.println("Failed to create user.");
			}
			
			if (isCreated) {
				I.setOnHidden(event -> {
				  GLogIn loginPage = new GLogIn(getStage(), getDatabase());
				  getStage().setScene(loginPage.getScene());
				  });
				I.show();
			}

		});
	}

}
