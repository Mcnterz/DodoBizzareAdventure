package pages;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import model.User;
import utilities.Database;

public abstract class BasePage { // abstract class that can be extended to other pages

	// instance variable
	private Stage stage; // the window
	private Scene scene; // content inside the window
	private BorderPane bp; // layout manager 
    private Database database; // reference to a class : database
	private User user; // optional user object 
	
	public BasePage(Stage stage, Database database, User user) {
		super();

		this.stage = stage;
	    this.database = database;
	    this.user = user;

	    this.bp = new BorderPane();
	    this.scene = new Scene(bp, 1000, 500);
		
		Initialize (); 
		AddComp (); 
		setLayout (); 
		setAction (); 
		setWindowTitle ("Home"); 
	}
	
	// abstract methods
		public abstract void Initialize();
		public abstract void AddComp();
		public abstract void setLayout();
		public abstract void setAction (); 
	
	public void setWindowTitle(String pageTitle) {
	    stage.setTitle("DoDo’s Bizarre Adventure | " + pageTitle);
	}
	
	public Stage getStage() {
		return stage;
	}
	public void setStage(Stage stage) {
		this.stage = stage;
	}
	public Scene getScene() {
		return scene;
	}
	public void setScene(Scene scene) {
		this.scene = scene;
	}
	public BorderPane getBp() {
		return bp;
	}
	public void setBp(BorderPane bp) {
		this.bp = bp;
	}
	public Database getDatabase() {
		return database;
	}
	public void setDatabase(Database database) {
		this.database = database;
	}
	
	public User getUser() {
	    if (user == null) {
	        System.out.println("⚠️ Warning: getUser() returned null in " + this.getClass().getSimpleName());
	    }
	    return user;
	}
	
	public void setUser(User user) {
		this.user = user;
	}

	
}

