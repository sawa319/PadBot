package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class OOlIO0l {
    public final String Il;
    public final String lI;

    public OOlIO0l(String str, String str2) {
        AbstractC0000a.OO0(str2, "message");
        this.Il = str;
        this.lI = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OOlIO0l)) {
            return false;
        }
        OOlIO0l oOlIO0l = (OOlIO0l) obj;
        return AbstractC0000a.lI(this.Il, oOlIO0l.Il) && AbstractC0000a.lI(this.lI, oOlIO0l.lI);
    }

    public final int hashCode() {
        return this.lI.hashCode() + (this.Il.hashCode() * 31);
    }

    public final String toString() {
        return "IntegrityFailure(reason=" + this.Il + ", message=" + this.lI + ")";
    }
}
