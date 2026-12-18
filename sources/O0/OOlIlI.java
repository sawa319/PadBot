package O0;

import java.io.File;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class OOlIlI extends AbstractC0000a {
    public final File O0O0;

    public OOlIlI(File file) {
        this.O0O0 = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OOlIlI) && AbstractC0000a.lI(this.O0O0, ((OOlIlI) obj).O0O0);
    }

    public final int hashCode() {
        return this.O0O0.hashCode();
    }

    public final String toString() {
        return "Success(file=" + this.O0O0 + ")";
    }
}
