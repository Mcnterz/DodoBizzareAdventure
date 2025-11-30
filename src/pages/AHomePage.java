package pages;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.HolidayPackage;
import model.User;
import utilities.Database;

public class AHomePage extends BasePage {

	private User currentUser;
	
	private Menu menu; 
	private MenuBar menubar; 
	private MenuItem homeMi,transactionMi, logoutMi; 
	
	private TableView<HolidayPackage> packageRecap ; 
	private TableColumn <HolidayPackage, String> pIdC, pNameC, pDescC, pDestC;
	private TableColumn <HolidayPackage, Integer> pPriceC; 
	
	private Label welcomeLb, headerLb, pNameLb, pDescLb, pDestLb, pPriceLb;
	private TextField pNameTf, pDestTf, pPriceTf; 
	private TextArea pDescTa; 
	private Button addBt, deleteBt, updateBt; 
	
	private VBox centerVb, nameVb, descVb, destVb, priceVb, inputFVb ; 
	private FlowPane buttonFp; 
	
	private Alert AE, AS, UE, US, DE,DS; 
	
	public AHomePage(Stage stage, Database database, User currentUser) {
		super(stage, database, currentUser);
		this.currentUser = currentUser;
		setWindowTitle("Home"); 
	}
	
	@Override
	public void Initialize() {
		menu = new Menu ("Dashboard"); 
		menubar = new MenuBar (menu); 

		homeMi = new MenuItem ("Home"); 
		transactionMi = new MenuItem ("Transaction"); 
		logoutMi = new MenuItem ("Logout");
		
		welcomeLb = new Label ("Hello, " + getUser().getuUsername()); 
		headerLb = new Label ("Active Holiday Package"); 
		packageRecap = new TableView<>();
		
		pNameLb = new Label ("Package Name"); 
		pDescLb = new Label ("Package Description"); 
		pDestLb = new Label ("Destination"); 
		pPriceLb = new Label ("Price");
		
		pNameTf = new TextField();
		pDescTa = new TextArea();
		pDestTf = new TextField();
		pPriceTf = new TextField();
		
		addBt = new Button ("Add Package"); 
		updateBt = new Button ("Update Package"); 
		deleteBt = new Button ("Delete Package"); 
		
		centerVb = new VBox (10); 
		nameVb = new VBox (5); 
		descVb = new VBox (5); 
		destVb = new VBox (5); 
		priceVb = new VBox (5); 
		inputFVb = new VBox (10); 
		
		buttonFp = new FlowPane ();
		
		AE = new Alert (Alert.AlertType.ERROR); 
		AS = new Alert (Alert.AlertType.INFORMATION);
		
		UE = new Alert (Alert.AlertType.ERROR); 
		US = new Alert (Alert.AlertType.INFORMATION);
		
		DE = new Alert (Alert.AlertType.ERROR); 
		DS = new Alert (Alert.AlertType.INFORMATION);
		
		packageRecap = new TableView <> (); 
		
		pIdC = new TableColumn<HolidayPackage, String> ("Package ID"); 
		pIdC.setCellValueFactory(new PropertyValueFactory<>("pId"));
		
		pNameC = new TableColumn<HolidayPackage, String> ("Package Name"); 
		pNameC.setCellValueFactory(new PropertyValueFactory<>("pName"));
		
		pDescC = new TableColumn<HolidayPackage, String> ("Package Description"); 
		pDescC.setCellValueFactory(new PropertyValueFactory<>("pDesc"));
		
		pDestC = new TableColumn<HolidayPackage, String> ("Destination"); 
		pDestC.setCellValueFactory(new PropertyValueFactory<>("pDest"));
		
		pPriceC = new TableColumn<HolidayPackage, Integer> ("Price"); 
		pPriceC.setCellValueFactory(new PropertyValueFactory<>("pPrice"));
		
	    Database db = getDatabase();
	   
	    if (db != null) {
	    	List<HolidayPackage> fetchedItems = db.getAllHolidayPackages();
	    	if (fetchedItems != null) {
	    	    packageRecap.setItems(FXCollections.observableArrayList(fetchedItems)); 
	    	}
	    }
		
	}

	@Override
	public void AddComp() {
		menu.getItems().addAll(homeMi, transactionMi, logoutMi); 
		packageRecap.getColumns().addAll(pIdC, pNameC, pDescC, pDestC, pPriceC); 
		
		centerVb.getChildren().addAll(welcomeLb, headerLb, packageRecap); 
		nameVb.getChildren().addAll(pNameLb, pNameTf); 
		descVb.getChildren().addAll(pDescLb, pDescTa); 
		destVb.getChildren().addAll(pDestLb, pDestTf); 
		priceVb.getChildren().addAll(pPriceLb, pPriceTf); 
		inputFVb.getChildren().addAll(nameVb, descVb, destVb, priceVb, buttonFp); 
		
		buttonFp.getChildren().addAll(addBt,updateBt,deleteBt); 
		
		packageRecap.getItems().clear(); 
		packageRecap.getItems().addAll(getDatabase().getAllHolidayPackages()); 
		
		// Alert 
		AE.setTitle("Validation Error");
		AE.setHeaderText("Error");
		AE.setContentText("All fields must be filled.");
		
		AS.setTitle("Success");
		AS.setHeaderText("Message");
		AS.setContentText("Holiday package added successfully.");
		
		UE.setTitle("Validation Error");
		UE.setHeaderText("Error");
		UE.setContentText("No package selected to update.");
		
		US.setTitle("Success");
		US.setHeaderText("Message");
		US.setContentText("Holiday package updated successfully.");
		
		DE.setTitle("Validation Error");
		DE.setHeaderText("Error");
		DE.setContentText("No package selected for deletion.");
		
		DS.setTitle("Success");
		DS.setHeaderText("Message");
		DS.setContentText("Holiday package deleted successfully.");
	}

	@Override
	public void setLayout() {
		getBp().setTop(menubar);
		getBp().setCenter(centerVb);
		getBp().setBottom(inputFVb);
		
		welcomeLb.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		
		nameVb.setMaxWidth(400);
		descVb.setMaxWidth(400);
		destVb.setMaxWidth(400);
		priceVb.setMaxWidth(400);
		
		// Setting gap & padding
		centerVb.setPadding(new Insets(15));
		centerVb.setPadding(new Insets(20, 20, 10, 20));

		buttonFp.setHgap(10);   
		buttonFp.setPadding(new Insets(10));
		
		inputFVb.setSpacing(15);
		inputFVb.setPadding(new Insets(15));
		inputFVb.setStyle("-fx-border-color: lightgray; -fx-padding: 15;");
		
		pDescTa.setPrefRowCount(2);
		pIdC.setMinWidth(100);
		pNameC.setMinWidth(150);
		pDescC.setMinWidth(250);
		pDestC.setMinWidth(150);
		pPriceC.setMinWidth(100);
		
		pNameLb.setFont(Font.font("Arial", FontWeight.BOLD, 12));
		pDescLb.setFont(Font.font("Arial", FontWeight.BOLD, 12));
		pDestLb.setFont(Font.font("Arial", FontWeight.BOLD, 12));
		pPriceLb.setFont(Font.font("Arial", FontWeight.BOLD, 12));
		
		packageRecap.setMaxWidth(750); 
		packageRecap.setStyle("-fx-border-color: lightblue; -fx-border-width: 2;");
	}

	@Override
	public void setAction() {
		// Connecting the Menu Items 
		homeMi.setOnAction(e->{
			AHomePage homePage = new AHomePage(getStage(), getDatabase (), getUser()); 
			getStage().setScene(homePage.getScene());
		});
		
		transactionMi.setOnAction(e->{
			ATransactionPage transactionPage = new ATransactionPage(getStage(), getDatabase(), getUser());
			getStage().setScene(transactionPage.getScene());
		});
		
		logoutMi.setOnAction(e->{
			GLogIn loginPage = new GLogIn(getStage(), getDatabase());
			getStage().setScene(loginPage.getScene());
		});
		
		// Row interactions 
		packageRecap.setOnMouseClicked(e -> {
		    HolidayPackage selected = packageRecap.getSelectionModel().getSelectedItem();
		    if (selected != null) {
		        pNameTf.setText(selected.getPName());
		        pDescTa.setText(selected.getPDesc());
		        pDestTf.setText(selected.getPDest());
		        pPriceTf.setText(String.valueOf(selected.getPPrice()));
		    }
		});
		
		// Button interactions 
		addBt.setOnAction(e -> {
		    // Validation: All fields must be filled
		    if (pNameTf.getText().isEmpty() || pDescTa.getText().isEmpty() ||
		        pDestTf.getText().isEmpty() || pPriceTf.getText().isEmpty()) {
		        AE.setContentText("All fields must be filled.");
		        AE.showAndWait();
		        return;
		    }

		    try {
		        // Try parsing price
		        int price = Integer.parseInt(pPriceTf.getText());

		        // Create and add package
		        String packageId = getDatabase().generatePackageId();
		        HolidayPackage newPackage = new HolidayPackage(
		            packageId,
		            pNameTf.getText(),
		            pDescTa.getText(),
		            pDestTf.getText(),
		            price
		        );

		        boolean success = getDatabase().addHolidayPackage(newPackage);

		        if (success) {
		            AS.showAndWait();
		            refreshTable();
		            clearInputFields();
		        }

		    } catch (NumberFormatException ex) {
		        AE.setContentText("Price must be a number.");
		        AE.showAndWait();
		    }
		});

		updateBt.setOnAction(e -> {
		    HolidayPackage selected = packageRecap.getSelectionModel().getSelectedItem();
		    
		    if (selected == null) {
		        UE.showAndWait();
		        return;
		    }

		    // Validation: All fields must be filled 
		    if (pNameTf.getText().isEmpty() || pDescTa.getText().isEmpty() ||
		        pDestTf.getText().isEmpty() || pPriceTf.getText().isEmpty()) {
		        AE.showAndWait();
		        return;
		    }

		    try {
		    	int price = Integer.parseInt(pPriceTf.getText());
		        HolidayPackage updatedPackage = new HolidayPackage(
		            selected.getPId(),
		            pNameTf.getText(),
		            pDescTa.getText(),
		            pDestTf.getText(),
		            price
		        );

		        boolean success = getDatabase().updateHolidayPackage(updatedPackage);

		        if (success) {
		            US.showAndWait();
		            refreshTable();
		            clearInputFields();
		        }

		    } catch (NumberFormatException ex) {
		        AE.setContentText("Price must be a number.");
		        AE.showAndWait();
		    }
		});


		deleteBt.setOnAction(e->{
			HolidayPackage selected = packageRecap.getSelectionModel().getSelectedItem();

			if (selected == null) {
				DE.showAndWait();
			    return;
			}

			boolean success = getDatabase().deleteHolidayPackage(selected.getPId());

			if (success) {
			    DS.showAndWait();
			    refreshTable();
			    clearInputFields();
			}
		});
		
		
	}
	
	private void refreshTable() {
	    packageRecap.getItems().clear();
	    packageRecap.getItems().addAll(getDatabase().getAllHolidayPackages());
	}
	
	private void clearInputFields() {
	    pNameTf.clear();
	    pDescTa.clear();
	    pDestTf.clear();
	    pPriceTf.clear();
	}
	
}
