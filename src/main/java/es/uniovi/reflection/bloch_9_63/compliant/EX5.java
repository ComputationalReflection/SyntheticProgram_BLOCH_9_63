package es.uniovi.reflection.bloch_9_63.compliant;

public class EX5 extends EX4 {

    public EX5 (Throwable t, String m)
    {
        super(t,m);
    }


    public EX5 (Throwable t, char c) {
        super(t, "foo");
    }
}
