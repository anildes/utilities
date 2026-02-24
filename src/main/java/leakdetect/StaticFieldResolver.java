package leakdetect;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;

public class StaticFieldResolver {

    public static Set<Field> resolve(Set<String> fieldRefs) {
        Set<Field> fields = new HashSet<>();

        for (String ref : fieldRefs) {
            try {
                int idx = ref.lastIndexOf('.');
                String className = ref.substring(0, idx);
                String fieldName = ref.substring(idx + 1);

                Class<?> clazz = Class.forName(className);
                Field f = clazz.getDeclaredField(fieldName);

                fields.add(f);

            } catch (Exception ignored) {
            }
        }

        return fields;
    }
}