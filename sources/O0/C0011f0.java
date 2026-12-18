package O0;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: O0.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0011f0 {
    public final Matcher Il;
    public C0009e0 lI;

    public C0011f0(Matcher matcher, CharSequence charSequence) {
        AbstractC0000a.OO0(charSequence, "input");
        this.Il = matcher;
    }

    public final List Il() {
        if (this.lI == null) {
            this.lI = new C0009e0(this);
        }
        C0009e0 c0009e0 = this.lI;
        AbstractC0000a.Ill(c0009e0);
        return c0009e0;
    }
}
