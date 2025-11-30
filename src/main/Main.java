package main;

import javafx.application.Application;
import javafx.stage.Stage;
import pages.GLogIn;
import utilities.Database;

public class Main extends Application{


	public static void main(String[] args) {
		launch (args); 
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		primaryStage.setTitle ("DoDo’s Bizarre Adventure"); 
		
		Database database = new Database(); 
		GLogIn login = new GLogIn(primaryStage, database); 
		
		primaryStage.setScene(login.getScene());
		primaryStage.show();
		
	}

}
