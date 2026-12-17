package tn.esprit.gestionzoo.exceptions;

public class ZooFullException extends Exception {
    public ZooFullException() {
        super("Zoo is full, cannot add another animal.");
    }

    public ZooFullException(String msg) {
        super(msg);
    }
}
