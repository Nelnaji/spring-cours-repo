package be.nel.naji.correctionbibliotheque.dl.exception;

public class EmailExisteDejaException extends RuntimeException {
  public EmailExisteDejaException(String message) {
    super(message);
  }
}
