package O0;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v3 O0.g1[], still in use, count: 1, list:
  (r3v3 O0.g1[]) from 0x002a: INVOKE (r3v3 O0.g1[]) STATIC call: O0.a.O0Il(java.lang.Enum[]):O0.OO0OlI A[MD:(java.lang.Enum[]):O0.OO0OlI (m)] (LINE:43)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class g1 {
    INTERACTIVE("interactive"),
    UID_ZERO_SH("uid0_sh"),
    BATCH_SH("batch_sh");

    public static final List II;
    public static final lI0O lI;
    public final String Il;

    static {
        g1 g1Var = INTERACTIVE;
        g1 g1Var2 = UID_ZERO_SH;
        g1 g1Var3 = BATCH_SH;
        AbstractC0000a.O0Il(g1VarArr);
        lI = new lI0O(3);
        II = OOlI.llIlIl(g1Var, g1Var2, g1Var3);
    }

    public g1(String str) {
        super(str, i);
        this.Il = str;
    }

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) IlI.clone();
    }
}
