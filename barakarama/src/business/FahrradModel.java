package business;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import fileCreatorsBaraka.ConcreteCreatorBaraka;
import fileCreatorsBaraka.ConcreteCreatorBarakaTxt;
import fileCreatorsBaraka.ReaderCreatorBaraka;
import fileCreatorsBaraka.ReaderProductBaraka;
import ownUtil.ObservableBaraka;
import ownUtil.ObserverBaraka;

public class FahrradModel implements ObservableBaraka{
	
	private static FahrradModel instance;
	private FahrradModel() {
		
	}
	public static FahrradModel getInstance() {
		if(instance == null) {
			instance = new FahrradModel();
		}
		return instance;
	}
	
	private Vector<ObserverBaraka> observers = new Vector<ObserverBaraka>();
	
	@Override
	public void addObserverBaraka(ObserverBaraka obs) {
		this.observers.addElement(obs);
		
	}

	@Override
	public void removeObserverBaraka(ObserverBaraka obs) {
		this.observers.removeElement(obs);
		
	}

	@Override
	public void notifyObserverBaraka() {
		for(ObserverBaraka obs : this.observers) {
			obs.update();
		}
		
	}
	
	private ArrayList<Fahrrad> fahreader = new ArrayList<>();

	

	public ArrayList<Fahrrad> getFahreader() {
		return fahreader;
	}
	public void addFahrrad(Fahrrad fahrrad) {
		this.fahreader.add(fahrrad);
		notifyObserverBaraka();
	}
	
	
	 public void leseAusCsvDatei(String typ) throws IOException{
	      		ReaderCreatorBaraka creatorBaraka = new ConcreteCreatorBaraka();
	      		ReaderProductBaraka productBaraka = creatorBaraka.factoryMethod();
	      		
	      			String[] zeile = productBaraka.leseAusdatei();
	      			this.fahreader.add(new Fahrrad(zeile[0], 
	      				zeile[1], 
	      				zeile[2], 
	      				zeile[3].charAt(0), 
	      				zeile[4].split("_")));
	      				productBaraka.schliesseDatei();
	      				notifyObserverBaraka();
	      				
		}
	 
	 public void leseAustxtDatei(String typ) throws IOException{
   		ReaderCreatorBaraka creatorBaraka = new ConcreteCreatorBarakaTxt();
   		ReaderProductBaraka productBaraka = creatorBaraka.factoryMethod();
		
   			String[] zeile = productBaraka.leseAusdatei();
   			this.fahreader.add(new Fahrrad(zeile[0], 
	      				zeile[1], 
	      				zeile[2], 
	      				zeile[3].charAt(0), 
	      				zeile[4].split("_")));
   				productBaraka.schliesseDatei();
   				notifyObserverBaraka();
   				
	}
			
		public void schreibeFahrraederInCsvDatei() throws IOException {
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
				for(Fahrrad fahrrad:this.fahreader) {
					aus.write(fahrrad.gibFahrradZurueck(';'));
				}
				aus.close();
		}

		
}
