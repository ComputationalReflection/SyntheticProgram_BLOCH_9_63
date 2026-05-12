package es.uniovi.reflection.bloch_9_63.not_covered;

public class A1 {
    private int intVar = 1;
    protected String stringVar = "b";

    public void throwException()
    {
        String message = "Value: " + intVar + "o" + stringVar;
        new CustomRuntimeException(message);
        new CustomRuntimeException(String.format("Error %s", stringVar));
    }
}
