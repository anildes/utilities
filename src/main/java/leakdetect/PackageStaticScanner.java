package leakdetect;

import org.reflections.Reflections;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PackageStaticScanner {

    private static final Set<String> matches = new HashSet<>();

    public static void scanPackage(String basePackage) {

        Reflections reflections = new Reflections(basePackage);
        Set<Class<?>> classes = reflections.getSubTypesOf(Object.class);

        for (Class<?> clazz : classes) {
        	Set<String> statics = StaticFieldDetector.findStaticFieldAccesses(clazz);

            if (!statics.isEmpty()) {
                for (String s : statics) {
                    if (matches.add(s)) {
                        System.out.println("🚨 STATIC FIELD FOUND: " + s);
                    }
                }
            }
        }
    }

    public static void reset() {
        matches.clear();
    }
}