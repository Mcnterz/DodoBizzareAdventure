package pages;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Spinner;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.HolidayPackage;
import model.User;
import utilities.Database;

public class UHomePage extends BasePage{
	
	private User currentUser;
	
	private Menu menu; 
	private MenuBar menubar; 
	private MenuItem homeMi,cartMi, logoutMi; 
	
	private ListView <HolidayPackage> packageListView;
	private Label welcomeLb, detailLb, leftLb, rightLb, nameLb, descLb, destLb, priceLb; 
	private Spinner <Integer> quantityS; 
	private Button addToCartBt; 
	private ObservableList<HolidayPackage> holidayPackages = FXCollections.observableArrayList();
	
	private VBox rightPane, leftPane, centerContent;
	private HBox mainPane,lHBox,rHBox;
	private Alert error, success; 
	
	public UHomePage(Stage stage, Database database, User currentUser) {
	    super(stage, database, currentUser); 
	    this.currentUser = currentUser;
	    setWindowTitle("Home"); 
	}
	
	@Override
	public void Initialize() {
		menu = new Menu ("Dashboard"); 
		menubar = new MenuBar (menu); 

		homeMi = new MenuItem ("Home"); 
		cartMi = new MenuItem ("Cart"); 
		logoutMi = new MenuItem ("Logout");
		
		packageListView = new ListView <> (); 
		
		welcomeLb = new Label ("Welcome, " + getUser().getuUsername()); 
		detailLb = new Label ("Please select a holiday package :D "); 
		leftLb = new Label ("Active Holiday Package");
		rightLb = new Label ("Holiday Package Details"); 
		nameLb = new Label (); 
		descLb = new Label (); 
		destLb = new Label (); 
		priceLb = new Label (); 
		
		quantityS = new Spinner <> (0,999,0); 
		addToCartBt = new Button ("Add to cart");
	
		rightPane = new VBox (10); 
		leftPane = new VBox (10); 
		mainPane = new HBox (20); 
		centerContent = new VBox(10, welcomeLb, mainPane);
		
		lHBox = new HBox (leftLb);
		rHBox = new HBox (rightLb);
		
		error = new Alert (Alert.AlertType.ERROR); 
		success = new Alert (AlertType.INFORMATION);
		
        holidayPackages = getDatabase().getAllHolidayPackages();
	
        packageListView.setItems(holidayPackages);
        packageListView.setCellFactory(lv -> new ListCell<HolidayPackage>() {
            @Override
            protected void updateItem(HolidayPackage hp, boolean empty) {
                super.updateItem(hp, empty);
                setText(empty || hp == null ? "" : hp.getPName());
            }
        });
	
	}

	@Override
	public void AddComp() {
		if (getDatabase() == null || getUser() == null) {
	        System.out.println("Null reference: database or user is missing.");
	        return;
	    }

	    menu.getItems().addAll(homeMi, cartMi, logoutMi); 
	
		rightPane.getChildren().addAll(rHBox, detailLb, nameLb, descLb, destLb, priceLb, quantityS, addToCartBt);
		leftPane.getChildren().addAll(lHBox, packageListView);
		mainPane.getChildren().addAll(leftPane,rightPane); 
		
		// Alert 
		error.setTitle("Invalid Quantity");
		error.setHeaderText("Error");
		error.setContentText("Please enter a valid quantity. Quantity cannot be empty or zero.");
		
		success.setTitle("Item Added");
		success.setHeaderText("Message");
		success.setContentText("The holiday package has been succesfully added to your cart!");
	}

	@Override
	public void setLayout() {
		// Styling the Welcome label
	    welcomeLb.setFont(Font.font("Arial", FontWeight.BOLD, 32));
	    VBox.setMargin(welcomeLb, new Insets(20, 0, 20, 0));
	    
	    // Styling PackageListView
		packageListView.setPrefWidth(200);
		packageListView.setPrefHeight(250);
		packageListView.setStyle("-fx-selection-bar: #4682B4;");
		packageListView.setStyle("-fx-background-color: white;-fx-border-color: #333333;-fx-border-width: 1;-fx-control-inner-background: white;");
		
		// Left pane 
		leftPane.setMinWidth(400);
		leftPane.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5; -fx-padding: 10;"); 
		leftPane.setPadding(new Insets(10));
		leftLb.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: white;");
		leftLb.setPadding(new Insets(5));
		leftLb.setMinWidth(leftPane.getWidth());
		
		// Right pane 
		rightPane.setMinWidth(400);
		rightPane.setStyle("-fx-background-color: linear-gradient(to bottom, #6ca0dc, #3b679e); -fx-border-color: black;-fx-border-width: 2;-fx-border-radius: 5; -fx-padding: 10;");
		rightPane.setSpacing(8);
		rightPane.setPadding(new Insets(15));
		rightLb.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: white;");
		rightLb.setPadding(new Insets(5));
		rightLb.setMinWidth(rightPane.getWidth());
		
		// Main pane 
		mainPane.setPadding(new Insets(20));
	    mainPane.setSpacing(40);
	    mainPane.setAlignment(Pos.CENTER);
		
	    // Center Content
	    centerContent.setPadding(new Insets(20));
	    centerContent.setStyle("-fx-alignment: center;");
	    
	    lHBox.setStyle("-fx-background-color: #333333;");
	    lHBox.setPadding(new Insets(5));

	    rHBox.setStyle("-fx-background-color: #333333;");
	    rHBox.setPadding(new Insets(5));

	    // Label 
	    nameLb.setFont(Font.font("Arial", FontWeight.BOLD, 18));
	    descLb.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
	    destLb.setFont(Font.font("Arial", FontWeight.BOLD, 14));
	    priceLb.setFont(Font.font("Arial", FontWeight.BOLD, 14));
	    
		quantityS.setVisible(false);
        addToCartBt.setVisible(false);
        
        getBp().setTop(menubar);
        getBp().setCenter(centerContent);
   
	}

	@Override
	public void setAction() {
		// Connecting the menu items 
		homeMi.setOnAction(e->{
			UHomePage homePage = new UHomePage(getStage(), getDatabase (), getUser()); 
			getStage().setScene(homePage.getScene());
		});
		
		cartMi.setOnAction(e->{
			UCartPage cartPage = new UCartPage(getStage(), getDatabase(), getUser());
			getStage().setScene(cartPage.getScene());
		});
		
		logoutMi.setOnAction(e->{
			GLogIn loginPage = new GLogIn(getStage(), getDatabase());
			getStage().setScene(loginPage.getScene());
		});
		
		packageListView.setOnMouseClicked(e -> {
			HolidayPackage selectedPackage = packageListView.getSelectionModel().getSelectedItem();
			
		    if (selectedPackage != null) {
		        detailLb.setVisible(false);
		        nameLb.setText(selectedPackage.getPName());
		        descLb.setText(selectedPackage.getPDesc());
		        destLb.setText(selectedPackage.getPDest());
		        priceLb.setText("Price: Rp " + selectedPackage.getPPrice());

		        if (quantityS.getValueFactory() != null) {
		            quantityS.getValueFactory().setValue(0);
		        }

		        quantityS.setVisible(true);
		        addToCartBt.setVisible(true);
		    }
		});

		// Add to cart handler
		addToCartBt.setOnAction(e -> {
			HolidayPackage selectedPackage = packageListView.getSelectionModel().getSelectedItem();
			int quantity = quantityS.getValue();
			
		    if (quantity <= 0) {
		        error.show();
		        return;
		    }

		    if (selectedPackage != null) {
		        boolean inserted = getDatabase().addToCart(getUser().getuId(), selectedPackage.getPId(), quantity);
		        if (inserted) {
		            success.show();
		        } else {
		            error.setContentText("Failed to add to cart. Try again.");
		            error.show();
		        }
		    }
		});	
	}
	
}
