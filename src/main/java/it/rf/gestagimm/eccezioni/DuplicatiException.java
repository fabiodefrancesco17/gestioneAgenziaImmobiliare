package it.rf.gestagimm.eccezioni;

public class DuplicatiException extends RuntimeException {

	public DuplicatiException(String messaggio) {
		
		super(messaggio);
	}
}
