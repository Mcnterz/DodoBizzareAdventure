module moduleinfo {	
		
	exports main;
		
	requires javafx.base;
	requires javafx.graphics;
	requires javafx.controls;
	requires java.sql;

	opens model to javafx.base;
	
}