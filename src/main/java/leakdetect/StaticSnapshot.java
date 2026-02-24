package leakdetect;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class StaticSnapshot {

    private final Map<Field, Object> beforeValues = new HashMap<>();

    public void capture(Iterable<Field> fields) {
        try {
            for (Field f : fields) {
                f.setAccessible(true);
                beforeValues.put(f, f.get(null));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void compareAndReport() {
        for (Map.Entry<Field, Object> entry : beforeValues.entrySet()) {
            Field f = entry.getKey();
            Object before = entry.getValue();

            try {
                Object after = f.get(null);

                if (!safeEquals(before, after)) {
                    System.out.println(
                        "🔥 STATIC CHANGED: "
                        + f.getDeclaringClass().getName()
                        + "." + f.getName()
                        + " | before=" + before
                        + " after=" + after
                    );
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean safeEquals(Object a, Object b) {
        return a == null ? b == null : a.equals(b);
    }
}