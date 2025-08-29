package smartloan;

import java.lang.reflect.Method;
public class AuditLogger {

    public static void logAnnotatedMethods(Class<?> clazz) {
        System.out.println("AuditLog Methods in " + clazz.getSimpleName() + ":");
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(AuditLog.class)) {
                System.out.println(" - " + method.getName());
            }
        }
    }
}
