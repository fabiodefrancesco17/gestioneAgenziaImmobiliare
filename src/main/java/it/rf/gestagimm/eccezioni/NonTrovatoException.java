package it.rf.gestagimm.eccezioni;

public class NonTrovatoException extends RuntimeException {
	
	public NonTrovatoException(String messaggio) {
		
		super(messaggio);
	}

}
