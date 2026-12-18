package O0;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: O0.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0036s0 implements Serializable {
    public final /* synthetic */ int Il = 0;
    public Object lI;

    public C0036s0() {
    }

    public static C0011f0 Il(C0036s0 c0036s0, CharSequence charSequence) {
        c0036s0.getClass();
        AbstractC0000a.OO0(charSequence, "input");
        Matcher matcher = ((Pattern) c0036s0.lI).matcher(charSequence);
        AbstractC0000a.O0O(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new C0011f0(matcher, charSequence);
        }
        return null;
    }

    public final String toString() {
        switch (this.Il) {
            case 0:
                return String.valueOf(this.lI);
            default:
                String string = ((Pattern) this.lI).toString();
                AbstractC0000a.O0O(string, "toString(...)");
                return string;
        }
    }

    public C0036s0(String str) {
        AbstractC0000a.OO0(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        AbstractC0000a.O0O(patternCompile, "compile(...)");
        this.lI = patternCompile;
    }

    public /* synthetic */ C0036s0(boolean z) {
    }
}
