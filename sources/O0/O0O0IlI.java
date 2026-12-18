package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O0O0IlI extends AbstractC0000a {
    public final String O0O0;

    public O0O0IlI(String str) {
        AbstractC0000a.OO0(str, "message");
        this.O0O0 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof O0O0IlI) && AbstractC0000a.lI(this.O0O0, ((O0O0IlI) obj).O0O0);
    }

    public final int hashCode() {
        return this.O0O0.hashCode();
    }

    public final String toString() {
        return Ill.II(new StringBuilder("Failed(message="), this.O0O0, ")");
    }
}
