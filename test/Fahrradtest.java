import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

import business.Fahrrad;

class Fahrradtest {

	@Test
	void test() {
		Fahrrad fahrrad = new Fahrrad("Liv Devote", "884", "Gravelbike", 'D', new String [] {"S", "XS"});
		BooleanSupplier bs = ()-> fahrrad.getName().equals("Liv Devote");
		assertTrue(bs);
		
		//Liv Devote ,884, Gravelbike,Damen,S,XS
	}
	
	@Test
	void test2() {
//	Fahrrad fahrrad = new Fahrrad("Liv Devote", "884", "Gravelbike", 'D', null);
	//	BooleanSupplier bs = ()-> fahrrad.getName().equals("Liv Devote");
	//	assertTrue(bs);
		Throwable exs = assertThrows(IllegalArgumentException.class, () ->new Fahrrad("Liv Devote", "884", "Gravelbike", 'D', null));
		
		//Liv Devote ,884.Gravelbike,Damen,S,XS
	}

}
