package no.uio.aeroscript.typechecks;

public class TypeError  extends RuntimeException {
    public TypeError(String errorMessage) {
        super (errorMessage);
    }
}
