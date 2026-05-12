package es.uniovi.reflection.bloch_9_63.noncompliant;

public abstract class EX4 extends Exception {

    String message;

    public EX4 (Throwable t, String m)
    {
        message = m;
    }

}
