package pages;

import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.CartDisplay;
import model.TransactionDetail;
import model.User;
import utilities.Database;

public class UCartPage extends BasePage{

	private Menu menu; 
	private MenuBar menubar; 
	private MenuItem homeMi,cartMi, logoutMi; 
	
	private Label titleLb, priceLb; 
	private TableView <CartDisplay> cartRecap; 
	private TableColumn <CartDisplay, String> pNameC; 
	private TableColumn <CartDisplay, Integer> pPriceC, qtyC, totalC; 
		
	private Button checkoutBt;
	private Alert error, success; 
	
	private VBox cartVb; 
	
	public UCartPage(Stage stage, Database database, User user) {
		super(stage, database, user);
		setWindowTitle("Cart"); 
	}

	@Override
	public void Initialize() {
		menu = new Menu ("Dashboard"); 
		menubar = new MenuBar (menu); 

		homeMi = new MenuItem ("Home"); 
		cartMi = new MenuItem ("Cart"); 
		logoutMi = new MenuItem ("Logout");
		
		titleLb = new Label ("Your Cart"); 
		priceLb = new Label (); 
		
		cartRecap = new TableView<CartDisplay> (); 
		
		pNameC = new TableColumn<CartDisplay, String> ("Package Name"); 
		pNameC.setCellValueFactory(new PropertyValueFactory<>("packageName"));
		
		pPriceC = new TableColumn<CartDisplay, Integer> ("Price"); 
		pPriceC.setCellValueFactory(new PropertyValueFactory<>("price"));
		
		qtyC = new TableColumn<CartDisplay, Integer> ("Quantity"); 
		qtyC.setCellValueFactory(new PropertyValueFactory<>("quantity"));
		
		totalC = new TableColumn<CartDisplay,Integer> ("Total"); 
		totalC.setCellValueFactory(new PropertyValueFactory<>("total"));
		
		checkoutBt = new Button ("Checkout");
		error = new Alert (Alert.AlertType.ERROR); 
		success = new Alert (Alert.AlertType.INFORMATION);
		
		cartVb = new VBox (10); 

		 User user = getUser();
	     Database db = getDatabase();
	   
	     	if (user != null && db != null) {
	    	    List<CartDisplay> fetchedItems = db.getCartDisplayByUserId(user.getuId());
	    	    if (fetchedItems != null) {
	    	        cartRecap.setItems(FXCollections.observableArrayList(fetchedItems)); 

	    	        int totalPrice = 0;
	    	        for (CartDisplay item : fetchedItems) {
	    	            totalPrice += item.getTotal(); 
	    	        }

	    	        priceLb.setText("Total Price: Rp " + totalPrice);
	    	    } else {
	    	        cartRecap.setItems(FXCollections.observableArrayList()); 
	    	        priceLb.setText("Total Price: Rp 0");
	    	    }
	    	}
	    }

	@Override
	public void AddComp() {
		menu.getItems().addAll(homeMi, cartMi, logoutMi);
		
		cartRecap.getColumns().addAll(pNameC, pPriceC, qtyC, totalC);
		cartVb.getChildren().addAll(titleLb, cartRecap, priceLb, checkoutBt);

		// Alert 
		error.setTitle("Empty Cart");
		error.setHeaderText("Error");
		error.setContentText("Your cart is empty. Please add items before proceeding to checkout.");
		
		success.setTitle("Transaction Successful");
		success.setHeaderText("Message");
		success.setContentText("Your transaction has been succesfully completed. Thankyou for your purchase!");
	}

	@Override
	public void setLayout() {
	    getBp().setTop(menubar);
	    getBp().setCenter(cartVb);

	    titleLb.setFont(Font.font("Arial", FontWeight.BOLD, 24));
	    
	    priceLb.setFont(Font.font("Arial", FontWeight.BOLD, 16));
	    priceLb.setAlignment(Pos.CENTER);

	    cartVb.setAlignment(Pos.CENTER);
	    cartVb.setSpacing(15); // reduce spacing a bit
	    cartVb.setStyle("-fx-padding: 30; -fx-background-color: #f9f9f9;");
	   
	    cartRecap.setMinHeight(200);
	    cartRecap.setMaxWidth(400);
	    cartRecap.setStyle("-fx-background-color: white; -fx-border-color: lightgray;");

	    pNameC.setMinWidth(150);
	    pPriceC.setMinWidth(80);
	    qtyC.setMinWidth(80);
	    totalC.setMinWidth(90);
	    
	    pNameC.setStyle("-fx-alignment: CENTER;");
	    pPriceC.setStyle("-fx-alignment: CENTER;");
	    qtyC.setStyle("-fx-alignment: CENTER;");
	    totalC.setStyle("-fx-alignment: CENTER;");

	    checkoutBt.setPrefWidth(100);
	    VBox.setMargin(checkoutBt, new javafx.geometry.Insets(10, 0, 0, 0));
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
				
			checkoutBt.setOnAction(e->{
			    Database db = new Database();
			    String userId = User.getCurrentUser().getuId();
			    
			    List<CartDisplay> cartItems = db.getCartDisplayByUserId(userId);
			    if (cartItems.isEmpty()) {
			    	error.showAndWait();
					return;
			    }
			    
			    String transactionId = db.generateTransactionId();
			    List<TransactionDetail> transactionDetails = new ArrayList<>();

			    for (CartDisplay item : cartItems) {
			        String packageId = db.getPackageIdByName(item.getPackageName()); // You need this method (see below)
			        int quantity = item.getQuantity();

			        transactionDetails.add(new TransactionDetail(transactionId, packageId, quantity));
			    }
			    
			    boolean transactionSuccess = db.insertTransaction(transactionId, userId, transactionDetails);
			    if (transactionSuccess) {
			        db.clearCart(userId);
			        
			        success.showAndWait();
			        
			        // Refresh table
			        ObservableList<CartDisplay> emptyList = FXCollections.observableArrayList();
			        cartRecap.setItems(emptyList);
			        
			        priceLb.setText("Total Price: Rp 0");
			    } 
			    
			});		
		
	}

}
