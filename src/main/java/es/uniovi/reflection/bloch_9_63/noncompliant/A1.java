package es.uniovi.reflection.bloch_9_63.noncompliant;

import es.uniovi.reflection.bloch_9_63.SuperClass;
import es.uniovi.reflection.bloch_9_63.Colour;
import es.uniovi.reflection.bloch_9_63.FooClass;

public class A1 extends SuperClass{

    private int intVar = 1;
    protected String stringVar = "b";
    char charVar = 'c';
    public static double doubleVar = 5.0;
    private long longVar = 9460730472580L;
    private Colour enumVar = Colour.RED;
    private Object objVar = "c";

    private FooClass fooVar = new FooClass("123", 1);
    private FooClass[] fooList = new FooClass[]{
            new FooClass("123", 1),
            new FooClass("456", 2)
    };
    public static final Object CONSTANT = new Object();

    public void tE()
    {
        new EX3("EX3"+ charVar +40);
    }

    public void throwException(int intParam)
    {
        EX1 e = new EX1("EX1"+ intVar, new Throwable());
        new EX2(e, "EX2"+ stringVar);
        new EX3("EX3"+ charVar +4);
        new EX3("EX3"+10+ charVar);
        new EX3(""+ intVar + stringVar + charVar);
        new EX5(new Throwable(),"EX6"+ charVar);
        new EX3(""+(intVar +10));

        int intLVar = 2;
        Exception twoFieldsResultConcat = new CustomRuntimeException("hello" + (intVar + intLVar));
        Exception noFieldConcatInTernaryOp = new CustomRuntimeException("Value: " + (intVar >= 60 ? "1" : "0"));
        Exception oneFieldConcatInTernaryOp = new CustomRuntimeException("Value: " + (intVar >= 60 ? intVar : "0"));

        Exception oneFieldConcat = new CustomException("hello" + intVar);
        Exception oneStringFieldConcat = new CustomRuntimeException("a" + stringVar);
        Exception oneFieldConcatByThisAndCause = new CustomRuntimeException(new Throwable(), "hello" + this.intVar);
        Exception oneLVarConcat = new CustomRuntimeException("hello" + intLVar);
        Exception twoSameTypeFieldsConcat = new CustomRuntimeException(intVar + intLVar + "goodbye");

        Exception oneFieldOneValueConcatAndCause = new CustomRuntimeException("hello" + charVar + 5, new Throwable());
        Exception threeDifferentTypeFieldsConcat = new CustomRuntimeException(charVar + "hello" + doubleVar + longVar + "o" + 9);
        Exception fiveDifferentTypeFieldsConcat = new CustomRuntimeException(stringVar + charVar + doubleVar + longVar + intVar + "");

        Exception oneObjectFieldConcat = new CustomRuntimeException("h" + 10 + fooVar);
        Exception oneArrayFieldConcat = new CustomRuntimeException("o" + fooList);
        Exception oneFieldConcatAndCause = new CustomRuntimeException(intVar + "0", oneFieldConcat);
        Exception oneFieldConcatInParam = new CustomRuntimeException("h", new CustomException(longVar + "hello" + intVar));

        Exception sameFieldTwiceInConcat = new CustomRuntimeException("Value: " + intVar + "o" + intVar);
        Exception fieldUsedInCauseParam = new CustomRuntimeException("h" + stringVar, new Exception(stringVar));

        new CustomRuntimeException("h" + enumVar);
        new CustomRuntimeException("h" + Colour.GREEN);
        new CustomException("hello" + (String) objVar);
        new CustomException((5 > 0 ? "Pos" : "Neg") + longVar);
        new CustomException("hello" + super.intVarSC);
        new CustomException("hello" + intVarSC);

        new CustomRuntimeException(intVar + "goodbye" + intLVar);
        new CustomRuntimeException("goodbye" + intVar + intLVar);
        new CustomRuntimeException(A1.doubleVar + "goodbye");
        new CustomRuntimeException(SuperClass.doubleStaticVarSC + "g");
        new CustomRuntimeException("g" + CONSTANT);

        new CustomRuntimeException("h" + fooVar.toString());
        new CustomRuntimeException(fooVar.getString() + "");
        new CustomRuntimeException(fooVar.getIntegerList() + "");
        new CustomRuntimeException("h" + ("o" + stringVar));

        String message = "Value: " + intVar + "o" + stringVar;
        new CustomRuntimeException(message + intVar);

        new CustomRuntimeException("hello" + String.valueOf(doubleVar));
        new CustomRuntimeException(String.format("Error %s", stringVar) + "");

        new CustomIOException(intParam + "");
    }
}
