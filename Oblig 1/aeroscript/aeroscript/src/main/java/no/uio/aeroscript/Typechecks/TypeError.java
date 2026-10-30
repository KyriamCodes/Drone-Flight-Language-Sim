package no.uio.aeroscript.Typechecks;

public class TypeError  extends RuntimeException {
    public TypeError(String errorMessage) {
        super (errorMessage);
    }
}
