package O0;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: O0.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class AbstractC0027n0 {
    public static final Method Il;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        AbstractC0000a.Ill(methods);
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (AbstractC0000a.lI(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                AbstractC0000a.O0O(parameterTypes, "getParameterTypes(...)");
                if (AbstractC0000a.lI(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        Il = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !AbstractC0000a.lI(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
