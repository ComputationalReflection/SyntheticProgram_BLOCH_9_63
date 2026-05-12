package es.uniovi.reflection.bloch_9_63.compliant;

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
        new EX3(charVar, 40);
    }

    public void throwException(int intParam)
    {
        EX1 e = new EX1(intVar, new Throwable());
        new EX2(e, stringVar);
        new EX3(charVar, 4);
        new EX3(charVar, 10);
        new EX3(charVar, intVar, stringVar);
        new EX5(new Throwable(), charVar);
        new EX3(intVar+10);

        int intLVar = 2;

        CustomRuntimeException withoutConcat = new CustomRuntimeException("hello");
        CustomIOException withoutFieldConcat = new CustomIOException("hello" + "goodbye");
        new CustomRuntimeException("h" + ("o" + "o"));

        Exception withExceptionConstructor = new Exception("hello" + intVar);
        new CustomRuntimeException("l", "Value: " + intVar + stringVar);
        new CustomException("h" + doubleVar, doubleVar, longVar);

        Exception oneFieldConcat = new CustomException(intVar);
        Exception oneStringFieldConcat = new CustomRuntimeException(stringVar);
        Exception oneFieldConcatByThisAndCause = new CustomRuntimeException(new Throwable(), this.intVar);
        Exception oneLVarConcat = new CustomRuntimeException(intLVar);
        Exception twoSameTypeFieldsConcat = new CustomRuntimeException(intVar + intLVar);

        Exception oneFieldOneValueConcatAndCause = new CustomRuntimeException(charVar, 5, new Throwable());
        Exception threeDifferentTypeFieldsConcat = new CustomRuntimeException(charVar, doubleVar, longVar, 9);
        Exception fiveDifferentTypeFieldsConcat = new CustomRuntimeException(charVar, doubleVar, intVar, longVar, stringVar);

        Exception oneObjectFieldConcat = new CustomRuntimeException(10, fooVar);
        Exception oneArrayFieldConcat = new CustomRuntimeException(fooList);
        Exception oneFieldConcatAndCause = new CustomRuntimeException(oneFieldConcat, intVar);
        Exception oneFieldConcatInParam = new CustomRuntimeException("h", new CustomException(longVar, intVar));

        Exception sameFieldTwiceInConcat = new CustomRuntimeException(intVar, intVar);
        Exception fieldUsedInCauseParam = new CustomRuntimeException(stringVar, new Exception(stringVar));

        new CustomRuntimeException(enumVar);
        new CustomRuntimeException(Colour.GREEN);
        new CustomException((String) objVar);
        new CustomException(5 > 0 ? "Pos" : "Neg", longVar);
        new CustomException(super.intVarSC);
        new CustomException(intVarSC);

        new CustomRuntimeException(intVar, intLVar);
        new CustomRuntimeException(intVar, intLVar);
        new CustomRuntimeException(A1.doubleVar);
        new CustomRuntimeException(SuperClass.doubleStaticVarSC);
        new CustomRuntimeException(CONSTANT);

        new CustomRuntimeException(fooVar.toString());
        new CustomRuntimeException(fooVar.getString());
        new CustomRuntimeException(fooVar.getIntegerList());
        new CustomRuntimeException(stringVar);

        String message = "Value: " + intVar + "o" + stringVar;

        new CustomRuntimeException(message, intVar);

        new CustomRuntimeException(String.valueOf(doubleVar));


        new CustomIOException(intParam);
    }
}
