package pages;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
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
import model.TransactionDisplay;
import model.User;
import utilities.Database;

public class ATransactionPage extends BasePage{

	private Menu menu; 
	private MenuBar menubar; 
	private MenuItem homeMi,transactionMi, logoutMi; 
	
	private Label transactionLb; 
	private VBox mainVb; 
	
	private TableView <TransactionDisplay> transactionRecap; 
	private TableColumn<TransactionDisplay, String> tIdC, uIdC, pIdC; 
	private TableColumn<TransactionDisplay, Integer> qtyC;
		
	public ATransactionPage(Stage stage, Database database, User currentUser) {
		super(stage, database, currentUser);
		setWindowTitle("Transaction"); 
	}
	
	@Override
	public void Initialize() {
		menu = new Menu ("Dashboard"); 
		menubar = new MenuBar (menu); 

		homeMi = new MenuItem ("Home"); 
		transactionMi = new MenuItem ("Transaction"); 
		logoutMi = new MenuItem ("Logout");
		
		transactionLb = new Label ("Transaction"); 
		mainVb = new VBox (); 
		
		transactionRecap = new TableView<TransactionDisplay> (); 
		
		tIdC = new TableColumn<TransactionDisplay, String> ("TransactionId"); 
		tIdC.setCellValueFactory(new PropertyValueFactory<>("tId"));
		
		uIdC = new TableColumn<TransactionDisplay, String> ("UserId"); 
		uIdC.setCellValueFactory(new PropertyValueFactory<>("uId"));
		
		pIdC = new TableColumn<TransactionDisplay, String> ("PackageId"); 
		pIdC.setCellValueFactory(new PropertyValueFactory<>("pId"));
		
		qtyC = new TableColumn<TransactionDisplay, Integer> ("Quantity"); 
		qtyC.setCellValueFactory(new PropertyValueFactory<>("qty"));
		
		Database db = getDatabase();
		   
		List<TransactionDisplay> fetchedTransactions = db.getAllTransactionDisplays();
		if (fetchedTransactions != null) {
		    transactionRecap.setItems(FXCollections.observableArrayList(fetchedTransactions));
		}
		
	}

	@Override
	public void AddComp() {
		menu.getItems().addAll(homeMi, transactionMi, logoutMi); 
		
		transactionRecap.getColumns().addAll(tIdC, uIdC, pIdC, qtyC);
		
		Database db = new Database();
		transactionRecap.getItems().clear(); 
		transactionRecap.getItems().addAll(db.getAllTransactionDisplays()); 
		
		mainVb.getChildren().addAll(transactionLb, transactionRecap);
	}

	@Override
	public void setLayout() {
		transactionLb.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		transactionRecap.setMaxWidth(600);
		
		tIdC.setMinWidth(150);
		uIdC.setMinWidth(150);
		pIdC.setMinWidth(150);
		qtyC.setMinWidth(150);
		
		getBp().setTop(menubar);
		getBp().setCenter(mainVb);
	
		mainVb.setSpacing(20);
		mainVb.setPadding(new Insets(20));

	}

	@Override
	public void setAction() {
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
		
	}



}
