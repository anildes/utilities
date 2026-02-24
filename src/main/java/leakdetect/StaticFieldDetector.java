package leakdetect;

import org.objectweb.asm.*;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

public class StaticFieldDetector {

    public static Set<String> findStaticFields(Class<?> clazz) {
        Set<String> staticFields = new HashSet<>();
        try {
            String resource = "/" + clazz.getName().replace('.', '/') + ".class";
            InputStream is = clazz.getResourceAsStream(resource);
            if (is == null) return staticFields;

            ClassReader reader = new ClassReader(is);

            reader.accept(new ClassVisitor(Opcodes.ASM9) {
                @Override
                public FieldVisitor visitField(int access, String name, String descriptor,
                                               String signature, Object value) {
                    if ((access & Opcodes.ACC_STATIC) != 0) {
                        staticFields.add(clazz.getName() + "." + name);
                    }
                    return super.visitField(access, name, descriptor, signature, value);
                }
            }, 0);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return staticFields;
    }
}