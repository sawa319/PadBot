package O0;

import android.view.InputEvent;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class l1 {
    public final Method II;
    public final Object Il;
    public final Method lI;

    public l1(Object obj, Method method, Method method2) {
        this.Il = obj;
        this.lI = method;
        this.II = method2;
    }

    public final void Il(InputEvent inputEvent) {
        Method method = this.II;
        if (method != null && method.getDeclaringClass().isInstance(inputEvent)) {
            try {
                method.invoke(inputEvent, 0);
            } catch (Throwable unused) {
            }
        }
        boolean z = this.lI.invoke(this.Il, inputEvent, 0) instanceof Boolean;
    }
}
