package main;

import gui.guiFahrradBurgeramt.FahrradControl;
import gui.guiFahrraederUndZubehoer.FahrraederUndZubehoerControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new FahrradControl(primaryStage);
		Stage fensterStaedtischeEinrichtungen = new Stage();
		new FahrraederUndZubehoerControl(fensterStaedtischeEinrichtungen);
		//Liv Devote ,884, Gravelbike,Damen,S,XS
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
