package leakdetect;

public class SimpleStaticHolder {

    public static String STATUS = "INIT";

    public static void changeStatus() {
        STATUS = "CHANGED";
    }
}