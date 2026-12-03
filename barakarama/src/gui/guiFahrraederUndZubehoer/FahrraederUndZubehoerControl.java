package gui.guiFahrraederUndZubehoer;
import business.FahrradModel;
import javafx.stage.Stage;
import ownUtil.ObserverBaraka;


public class FahrraederUndZubehoerControl implements ObserverBaraka{	
	private FahrraederUndZubehoerView
 		fahrraederUndZubehoerView;
	private FahrradModel fahrraederModel;
	public FahrraederUndZubehoerControl(Stage primaryStage){
 		this.fahrraederModel = FahrradModel.getInstance(); 
 		
		this.fahrraederUndZubehoerView 
		 	= new FahrraederUndZubehoerView(this, primaryStage,fahrraederModel );
		this.fahrraederModel.addObserverBaraka(this);
	}
	@Override
	public void update() {
		this.fahrraederUndZubehoerView.zeigeFahrraederAn();
		
	}
}

