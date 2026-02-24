package leakdetect;

import org.objectweb.asm.*;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

public class StaticFieldAccessScanner {

    public static Set<String> findAccessedStatics(Class<?> clazz) {
        Set<String> accessed = new HashSet<>();

        try {
            String resource = "/" + clazz.getName().replace('.', '/') + ".class";
            InputStream is = clazz.getResourceAsStream(resource);
            if (is == null) return accessed;

            ClassReader reader = new ClassReader(is);

            reader.accept(new ClassVisitor(Opcodes.ASM9) {
                @Override
                public MethodVisitor visitMethod(int access, String name,
                                                 String desc, String sig,
                                                 String[] exceptions) {

                    return new MethodVisitor(Opcodes.ASM9) {
                        @Override
                        public void visitFieldInsn(int opcode,
                                                   String owner,
                                                   String name,
                                                   String descriptor) {

                            if (opcode == Opcodes.GETSTATIC
                                    || opcode == Opcodes.PUTSTATIC) {

                                accessed.add(owner.replace('/', '.') + "." + name);
                            }
                        }
                    };
                }
            }, 0);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return accessed;
    }
}