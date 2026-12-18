package O0;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class d1 extends c1 {
    public static Float O0O0Il(String str) {
        AbstractC0000a.OO0(str, "<this>");
        try {
            C0036s0 c0036s0 = L0.Il;
            c0036s0.getClass();
            if (((Pattern) c0036s0.lI).matcher(str).matches()) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Double llIlIl(String str) {
        AbstractC0000a.OO0(str, "<this>");
        try {
            C0036s0 c0036s0 = L0.Il;
            c0036s0.getClass();
            if (((Pattern) c0036s0.lI).matcher(str).matches()) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
